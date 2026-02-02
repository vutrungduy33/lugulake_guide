const state = {
  user: loadUser(),
  rooms: [],
  calendarCache: new Map()
};

const pages = {
  home: document.getElementById("page-home"),
  rooms: document.getElementById("page-rooms"),
  booking: document.getElementById("page-booking"),
  orders: document.getElementById("page-orders"),
  map: document.getElementById("page-map"),
  discover: document.getElementById("page-discover"),
  me: document.getElementById("page-me")
};

let selectedRoomId = null;
let selectedCalendar = [];

function showPage(name) {
  Object.values(pages).forEach((page) => page.classList.add("hidden"));
  pages[name].classList.remove("hidden");
}

function initDates() {
  const checkinInput = document.getElementById("checkin-date");
  const checkoutInput = document.getElementById("checkout-date");
  const today = new Date();
  const tomorrow = new Date();
  tomorrow.setDate(today.getDate() + 1);
  checkinInput.value = formatDate(today);
  checkoutInput.value = formatDate(tomorrow);
}

async function renderHomeSummary() {
  const today = formatDate(new Date());
  const summaries = await Promise.all(state.rooms.map(async (room) => {
    const calendar = await fetchCalendar(room.id, today, formatDate(new Date(Date.now() + 86400000)));
    const available = calendar.length ? calendar[0].available : 0;
    return `${room.name} 可售 ${available} 间`;
  }));
  document.getElementById("home-room-summary").textContent = summaries.join(" · ");
}

async function renderRooms() {
  const checkin = document.getElementById("checkin-date").value;
  const checkout = document.getElementById("checkout-date").value;
  const list = document.getElementById("rooms-list");
  list.innerHTML = "";
  if (!checkin || !checkout || checkin >= checkout) {
    list.innerHTML = "<p class='muted'>请选择正确的入住与退房日期</p>";
    return;
  }
  const rooms = state.rooms;
  for (const room of rooms) {
    const calendar = await fetchCalendar(room.id, checkin, checkout);
    const total = calendar.reduce((sum, item) => sum + item.price, 0);
    const minAvailable = calendar.length ? Math.min(...calendar.map((item) => item.available)) : 0;
    const card = document.createElement("div");
    card.className = "card";
    card.innerHTML = `
      <h3>${room.name}</h3>
      <p class="muted">${room.viewType === "lake" ? "湖景" : "山景"} · 可住 ${room.capacity} 人</p>
      <p>总价：¥${total} · 可售：${minAvailable}</p>
      <button class="btn primary" ${minAvailable <= 0 ? "disabled" : ""}>预订</button>
    `;
    card.querySelector("button").addEventListener("click", () => {
      selectedRoomId = room.id;
      selectedCalendar = calendar;
      renderBookingSummary();
      showPage("booking");
      location.hash = "booking";
    });
    list.appendChild(card);
  }
}

function renderBookingSummary() {
  const checkin = document.getElementById("checkin-date").value;
  const checkout = document.getElementById("checkout-date").value;
  const guests = parseInt(document.getElementById("guest-count").value, 10);
  const room = state.rooms.find((item) => item.id === selectedRoomId);
  const total = selectedCalendar.reduce((sum, item) => sum + item.price, 0);
  document.getElementById("booking-summary").innerHTML = `
    <h3>${room.name}</h3>
    <p class="muted">${checkin} 至 ${checkout} · ${guests} 位</p>
    <p>应付金额：¥${total}</p>
  `;
}

async function renderOrders() {
  const list = document.getElementById("orders-list");
  list.innerHTML = "";
  const phone = state.user.phone;
  const query = phone ? `?phone=${encodeURIComponent(phone)}` : "";
  const orders = await apiGet(`/api/orders${query}`).catch(() => []);
  if (!orders.length) {
    list.innerHTML = "<p class='muted'>暂无订单</p>";
    return;
  }
  orders.forEach((order) => {
    const card = document.createElement("div");
    card.className = "card";
    card.innerHTML = `
      <h3>${order.roomName}</h3>
      <p class="muted">${order.checkinDate} 至 ${order.checkoutDate}</p>
      <p>金额：¥${order.totalAmount} · 状态：${order.status}</p>
      <div class="actions"></div>
    `;
    const actions = card.querySelector(".actions");
    if (order.status === "pending_payment") {
      const payBtn = document.createElement("button");
      payBtn.className = "btn primary";
      payBtn.textContent = "支付";
      payBtn.onclick = async () => {
        await apiPost(`/api/orders/${order.id}/pay`, {});
        renderOrders();
      };
      actions.appendChild(payBtn);
    }
    if (["pending_payment", "paid"].includes(order.status)) {
      const cancelBtn = document.createElement("button");
      cancelBtn.className = "btn danger";
      cancelBtn.textContent = "取消";
      cancelBtn.onclick = async () => {
        await apiPost(`/api/orders/${order.id}/cancel`, {});
        renderOrders();
      };
      actions.appendChild(cancelBtn);
    }
    if (order.status === "paid") {
      const refundBtn = document.createElement("button");
      refundBtn.className = "btn";
      refundBtn.textContent = "申请退款";
      refundBtn.onclick = async () => {
        await apiPost(`/api/orders/${order.id}/refund`, {});
        renderOrders();
      };
      actions.appendChild(refundBtn);
    }
    list.appendChild(card);
  });
}

function bindEvents() {
  document.getElementById("apply-date").addEventListener("click", renderRooms);
  document.getElementById("booking-form").addEventListener("submit", async (event) => {
    event.preventDefault();
    const payload = {
      roomId: selectedRoomId,
      checkinDate: document.getElementById("checkin-date").value,
      checkoutDate: document.getElementById("checkout-date").value,
      guests: parseInt(document.getElementById("guest-count").value, 10),
      contactName: document.getElementById("contact-name").value,
      contactPhone: document.getElementById("contact-phone").value,
      arriveTime: document.getElementById("arrive-time").value,
      note: document.getElementById("order-note").value,
      source: "direct"
    };
    try {
      const order = await apiPost("/api/orders", payload);
      await apiPost(`/api/orders/${order.id}/pay`, {});
      state.user.nickname = payload.contactName;
      state.user.phone = payload.contactPhone;
      saveUser(state.user);
      updateUserInfo();
      await renderOrders();
      showPage("orders");
      location.hash = "orders";
    } catch (err) {
      alert(err.message);
    }
  });
}

function updateUserInfo() {
  document.getElementById("user-name").textContent = state.user.nickname;
  document.getElementById("user-phone").textContent = state.user.phone || "未绑定";
}

function handleRoute() {
  const hash = location.hash.replace("#", "") || "home";
  if (pages[hash]) {
    showPage(hash);
  } else {
    showPage("home");
  }
  if (hash === "rooms") renderRooms();
  if (hash === "orders") renderOrders();
}

async function fetchRooms() {
  state.rooms = await apiGet("/api/rooms");
}

async function fetchCalendar(roomId, start, end) {
  const key = `${roomId}_${start}_${end}`;
  if (state.calendarCache.has(key)) {
    return state.calendarCache.get(key);
  }
  const response = await apiGet(`/api/rooms/${roomId}/calendar?start=${start}&end=${end}`);
  state.calendarCache.set(key, response.calendar);
  return response.calendar;
}

async function init() {
  initDates();
  await fetchRooms();
  await renderHomeSummary();
  await renderRooms();
  await renderOrders();
  updateUserInfo();
  bindEvents();
  handleRoute();
  window.addEventListener("hashchange", handleRoute);
}

init();

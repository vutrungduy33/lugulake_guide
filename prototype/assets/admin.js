const adminState = {
  rooms: [],
  orders: []
};

function renderDashboard() {
  const today = formatDate(new Date());
  const todayOrders = adminState.orders.filter((order) => order.createdAt.startsWith(today));
  const revenue = todayOrders.reduce((sum, order) => sum + order.totalAmount, 0);
  document.getElementById("metric-orders").textContent = todayOrders.length;
  document.getElementById("metric-revenue").textContent = `¥${revenue}`;
}

async function renderAdminRooms() {
  const container = document.getElementById("admin-rooms");
  container.innerHTML = "";
  adminState.rooms = await apiGet("/api/rooms");
  adminState.rooms.forEach((room) => {
    const card = document.createElement("div");
    card.className = "card";
    card.innerHTML = `
      <h3>${room.name}</h3>
      <p class="muted">${room.viewType === "lake" ? "湖景" : "山景"} · 可住 ${room.capacity} 人</p>
      <p>基础价：¥${room.basePrice} · 基础库存：${room.baseInventory}</p>
      <div class="actions">
        <button class="btn" data-id="${room.id}">编辑</button>
      </div>
    `;
    card.querySelector("button").addEventListener("click", () => fillRoomForm(room));
    container.appendChild(card);
  });
}

function fillRoomForm(room) {
  document.getElementById("room-name").value = room.name;
  document.getElementById("room-view").value = room.viewType;
  document.getElementById("room-capacity").value = room.capacity;
  document.getElementById("room-price").value = room.basePrice;
  document.getElementById("room-inventory").value = room.baseInventory;
  document.getElementById("room-form").dataset.roomId = room.id;
}

async function renderAdminOrders() {
  const container = document.getElementById("admin-orders");
  container.innerHTML = "";
  adminState.orders = await apiGet("/api/admin/orders");
  if (adminState.orders.length === 0) {
    container.innerHTML = "<p class='muted'>暂无订单</p>";
    return;
  }
  adminState.orders.forEach((order) => {
    const card = document.createElement("div");
    card.className = "card";
    card.innerHTML = `
      <h3>${order.roomName}</h3>
      <p class="muted">${order.checkinDate} 至 ${order.checkoutDate}</p>
      <p>入住人：${order.contactName} · ${order.contactPhone}</p>
      <p>金额：¥${order.totalAmount} · 状态：${order.status}</p>
      <div class="actions"></div>
    `;
    const actions = card.querySelector(".actions");
    if (order.status === "paid") {
      const checkinBtn = document.createElement("button");
      checkinBtn.className = "btn";
      checkinBtn.textContent = "标记已入住";
      checkinBtn.onclick = async () => {
        await apiPost(`/api/admin/orders/${order.id}/checkin`, {});
        renderAdminOrders();
      };
      actions.appendChild(checkinBtn);
    }
    if (order.status === "checked_in") {
      const completeBtn = document.createElement("button");
      completeBtn.className = "btn primary";
      completeBtn.textContent = "完成";
      completeBtn.onclick = async () => {
        await apiPost(`/api/admin/orders/${order.id}/complete`, {});
        renderAdminOrders();
      };
      actions.appendChild(completeBtn);
    }
    container.appendChild(card);
  });
}

function bindAdminForm() {
  document.getElementById("room-form").addEventListener("submit", async (event) => {
    event.preventDefault();
    const roomId = parseInt(event.currentTarget.dataset.roomId || 0, 10);
    const payload = {
      name: document.getElementById("room-name").value,
      viewType: document.getElementById("room-view").value,
      capacity: parseInt(document.getElementById("room-capacity").value, 10),
      basePrice: parseFloat(document.getElementById("room-price").value),
      baseInventory: parseInt(document.getElementById("room-inventory").value, 10)
    };
    if (roomId) {
      await apiPatch(`/api/admin/rooms/${roomId}`, payload);
    } else {
      await apiPost("/api/admin/rooms", payload);
    }
    event.currentTarget.reset();
    event.currentTarget.dataset.roomId = "";
    await renderAdminRooms();
    await renderAdminOrders();
    renderDashboard();
  });
}

async function initAdmin() {
  await renderAdminRooms();
  await renderAdminOrders();
  renderDashboard();
  bindAdminForm();
}

initAdmin();

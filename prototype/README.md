# P0 原型运行说明

本目录为 MVP P0 原型（纯前端 + LocalStorage）。

## 运行方式

在仓库根目录运行以下任一命令：

```bash
python -m http.server 8000
```

然后浏览器访问：

- `http://localhost:8000/prototype/index.html`（小程序原型）
- `http://localhost:8000/prototype/admin.html`（后台原型）

## 后端依赖（真实 API）

本原型已切换为真实后端 API（Spring Boot + MySQL）。
请先按 `backend/README.md` 启动后端服务，默认地址为 `http://localhost:8080`。

如需修改 API 地址，可在浏览器控制台执行：

```js
localStorage.setItem("apiBase", "http://localhost:8080")
```

## 功能覆盖（P0）

- 房型/房态/价格展示  
- 订单创建/支付（模拟）/取消  
- 后台房态与订单查看  
- 私域入口与专属券提示（示意）

## 说明

- 数据存储在浏览器 LocalStorage 中，刷新后仍可保留。  
- 为原型验证用途，未接入真实支付/数据库。  

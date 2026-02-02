# Spring Boot + MySQL 后端（P0）

## 启动 MySQL

```bash
docker compose -f backend/docker-compose.yml up -d
```

## 运行后端

```bash
cd backend
mvn spring-boot:run
```

默认端口：`http://localhost:8080`

## 核心接口（P0）

- `GET /api/rooms`
- `GET /api/rooms/{id}`
- `GET /api/rooms/{id}/calendar?start=YYYY-MM-DD&end=YYYY-MM-DD`
- `POST /api/orders`
- `GET /api/orders?phone=`
- `POST /api/orders/{id}/pay`
- `POST /api/orders/{id}/cancel`
- `POST /api/orders/{id}/refund`

### 后台
- `POST /api/admin/rooms`
- `PATCH /api/admin/rooms/{id}`
- `POST /api/admin/room-inventory`
- `POST /api/admin/room-prices`
- `GET /api/admin/orders`
- `POST /api/admin/orders/{id}/checkin`
- `POST /api/admin/orders/{id}/complete`

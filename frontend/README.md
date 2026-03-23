# School Attendance Frontend

Minimal React + Vite frontend for the School Attendance System.

## Features
- JWT Authentication (Access + Refresh tokens)
- In-memory token storage (tokens are lost on page refresh)
- Dev proxy to backend for `/auth` and `/api`
- Simple Dashboard that fetches today's attendances

## Prerequisites
- Node.js (v18+)
- npm
- Backend running on http://localhost:8080

## Getting Started
1. Install dependencies:
   ```bash
   cd frontend
   npm install
   ```
2. Start the dev server (http://localhost:5173):
   ```bash
   npm run dev
   ```

## Dev Proxy
Vite proxy is configured in `frontend/vite.config.js` to forward `/auth` and `/api` to `http://localhost:8080`.

## Security Note
Tokens are stored in memory via `src/tokenStore.js`. This avoids persistent storage but logs users out on page refresh. For production, consider HttpOnly cookies or hardened storage strategies.

# Frontend

This app is the React + Vite client for School Attendance System. It handles
login, role-aware navigation, scholar management screens, and attendance
marking through the backend API.

## Tech stack

The frontend uses a focused modern stack for UI, routing, and animation.

- React 19 with function components and hooks.
- React Router 7 for route definitions and guarded pages.
- Vite 8 for development server and production builds.
- Framer Motion for UI transitions and motion effects.
- Lucide React for icons.
- Plain CSS with design tokens in `index.css`.

## How it works

The application uses simple client-side state patterns.

- Auth state: `src/auth/tokenStore.js` stores access/refresh tokens, username,
  and role in `sessionStorage`, then exposes getters and auth helpers.
- Theme state: `src/context/ThemeContext.jsx` stores `light`/`dark` theme in
  `localStorage` and applies it to `document.documentElement`.
- Route protection: `src/components/ProtectedRoute.jsx` blocks private routes
  when no access token exists.
- API access: `src/api/apiClient.js` injects bearer tokens and handles refresh
  attempts on `401` responses.

## Prerequisites

You need the following tools and services.

- Node.js 18 or newer.
- npm.
- Backend API running on `http://localhost:8080`.

## Run locally

Use these commands from the `frontend` directory.

1. Install dependencies.
   ```bash
   npm install
   ```
2. Start the app in development mode.
   ```bash
   npm run dev
   ```
3. Optional: if your environment expects `npm start`, run:
   ```bash
   npm run dev
   ```

The Vite server runs on `http://localhost:5173` and proxies `/auth` and `/api`
to `http://localhost:8080` via `vite.config.js`.

## Scripts

Available package scripts from `package.json`:

- `npm run dev`: start Vite dev server.
- `npm run build`: create production build in `dist/`.
- `npm run preview`: preview production build locally.
- `npm run lint`: run ESLint.

## Map of the land

This structure helps you find where behavior lives.

```text
frontend/
  src/
    api/             # API client and request wrappers
    auth/            # Login and token storage
    components/      # Reusable UI and route/layout helpers
    context/         # Global React context providers
    pages/           # Route-level screens
    assets/          # Images and static frontend assets
    App.jsx          # Route tree and app composition
    main.jsx         # React entry point + ErrorBoundary mounting
    index.css        # Theme tokens and global styles
```

## Notes for contributors

Before opening a PR, run `npm run lint` and smoke-test login, dashboard, and
scholar CRUD flows with a running backend.

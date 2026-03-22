# Minimal React Tasks Frontend

This is a minimal React frontend (Vite) that consumes a REST API at `http://localhost:8080/api/v1/tasks`.

Features:
- Fetch and display all tasks
- Create a task (title + description)
- Toggle completed
- Edit title/description inline
- Delete a task

Run locally:

1. Install dependencies (optional):

```bash
npm install
```

2. Start a static server (works on Node 16 without Vite):

```bash
npm run start
```

Open http://localhost:5173 and ensure your backend is running on http://localhost:8080.

Notes:
- This version uses UMD React builds loaded from CDN and plain JS (no JSX), so no bundler is required.
- Uses only `fetch()` for API calls.
- Functional components and hooks (`useState`, `useEffect`) used.
- No external UI libraries.

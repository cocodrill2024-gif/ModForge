# ModForge Studio — foundation

A working, deliberately scoped first phase of a Minecraft mod development environment. Run `npm install && npm run dev`, then open the Vite URL. Data is persisted under `data/arcane-depths` on the server. API listens on localhost:3001 and Vite proxies `/api`.

## Implemented
- Persistent project tree, create and edit text files, tabs, save (Ctrl/Cmd+S), path filter, source ZIP export, light/dark theme and command palette (Ctrl/Cmd+Shift+P).
- Interactive Three.js cube model editor: orbit/pan/zoom, add/select/delete cubes, dimensions/position/rotation/color and editable JSON load/save. Texture studio provides a 16/32/64 pixel canvas, pencil/eraser, and PNG save to project or download.
- Optional real OpenAI-compatible chat-completions provider. Set `OPENAI_API_KEY`, optionally `OPENAI_BASE_URL` (full chat completions endpoint) and `OPENAI_MODEL` on the server. Only the active file is sent as context. Changes are proposed and must be accepted. Credentials are never shipped to the browser.
- Starter Fabric project files are illustrative, not verified or compiled.

## Important limitations
Not production ready; no authentication, multi-user isolation, permissions, conflict detection, AI retrieval index, Minecraft model export/animation, texture layers, language server/Monaco, visual programming, content editors, version verification, Git, terminal, or cloud build worker. The UI explicitly reports missing build infrastructure; it never manufactures a JAR. Do not expose this server publicly: it has no access controls and AI proposals are untrusted. Use a separately isolated, hardened worker for future Gradle builds, never the web server. No version/loader combination is claimed verified.

## API
`GET /api/files`, `GET /api/file?path=...`, `PUT /api/file` with `{path,content}`, `DELETE /api/file?path=...`, `GET /api/export`, `GET /api/status`, `POST /api/snapshot`, `GET /api/snapshots`, `POST /api/restore`, `GET/POST /api/asset`, `POST /api/assistant` with `{message,paths}`. Paths are project-relative. The assistant requires server-side provider configuration.

Snapshots contain the saved project files, not unsaved editor changes. Use the command palette to create or restore one. Restoring replaces the current project.

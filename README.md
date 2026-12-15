# LYCEUM | IX FABER LUDENS Renaissance

**LIA — Main Interface** is the React + TypeScript web application for LYCEUM | IX FABER LUDENS Renaissance, rewritten from the original Android Jetpack Compose foundation.

> Kami tidak sekadar menciptakan. Kami merancang karya yang bermakna.

## Features

- **Four-section navigation (`Beranda`, `Akademi`, `Studio`, `Setelan`)**: Responsive top navigation bar on desktop and fixed bottom navigation bar on mobile.
- **Beranda (`DashboardContent`)**: Welcome header, `AINUN CORE` card, quick-access cards for `Akademi` and `Studio`, and `Status fondasi` overview.
- **Akademi & Studio (`SectionPlaceholder`)**: Foundation module views preserving the original scope.
- **Setelan (`SettingsContent`)**: Light (`#F3F6FC` / `#243B63`) and dark (`#101827` / `#9DB9E8`) appearance toggle with restrained gold (`#C5A66A`) accents and `localStorage` preference persistence.

## Tech Stack

- React 19 + TypeScript
- Vite 6 (dev server on port `3000`)
- Tailwind CSS v4
- Lucide React icons

## Scripts

- `npm run dev` — Start development server on `0.0.0.0:3000`
- `npm run build` — Type-check and build production bundle
- `npm run lint` — Run ESLint and TypeScript checks

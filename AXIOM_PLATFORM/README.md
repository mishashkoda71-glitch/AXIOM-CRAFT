# AXIOM Platform

This folder is the home for the AXIOM website prototype and the planned account backend.

**Brand:** AXIOM  
**Domain:** https://axiomvisual.com (DNS/ownership must be verified before launch)  
**Identity:** one AXIOM ID shared by the website and AXIOM VISUALS  
**Theme:** black / violet

## Website prototype

The first responsive black-and-violet landing page is in `web/`:

- `web/index.html`
- `web/styles.css`
- `web/app.js`

To preview locally with Python installed:

```bash
cd AXIOM_PLATFORM/web
python -m http.server 8080
```

Then open `http://localhost:8080`. The sign-in dialog is explicitly a preview; no account backend is connected yet.

## Architecture and data model

- [Platform architecture](../docs/AXIOM_PLATFORM_ARCHITECTURE.md)
- [SQLite schema](database/001_initial_schema.sql)

## Planned components

- `web/` — public site, sign-in, profile, cosmetic catalog and account pages.
- `api/` — AXIOM ID, catalog, inventory and identity-ticket API.
- `database/` — schema and migrations.
- `integrations/payments/` — payment-provider adapter, disabled until provider eligibility, legal requirements and official API/webhook behavior are verified.

## Current status

The website is a static frontend prototype. The database schema is an initial design artifact. There is no running API, real registration/login, payment processing, deployed server, or production domain configuration yet.

No passwords, payment credentials, signing secrets, or provider API keys belong in this directory. The next implementation milestone is a small API with secure account/session handling, followed by connecting the website and AXIOM VISUALS.

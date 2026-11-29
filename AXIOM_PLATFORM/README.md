# AXIOM Platform

This folder is the planned home for the AXIOM website and account backend.

**Brand:** AXIOM  
**Domain:** https://axiomvisual.com (DNS/ownership not yet verified)  
**Identity:** one AXIOM ID shared by the website and AXIOM VISUALS  
**Theme:** black / violet

The architecture and first database model are documented here:

- [Platform architecture](../docs/AXIOM_PLATFORM_ARCHITECTURE.md)
- [SQLite schema](database/001_initial_schema.sql)

## Planned components

- `web/` — public site, sign-in, profile, cosmetic catalog and account pages.
- `api/` — AXIOM ID, catalog, inventory and identity-ticket API.
- `database/` — schema and migrations.
- `integrations/payments/` — payment-provider adapter, disabled until provider eligibility, legal requirements and official API/webhook behavior are verified.

## Current status

This is an architecture/data-model foundation, not a running website or deployed server. No passwords, payment credentials, signing secrets, or provider API keys belong in this directory.

The first implementation milestone is a small API with secure account/session handling, followed by the website and the AXIOM VISUALS client integration.

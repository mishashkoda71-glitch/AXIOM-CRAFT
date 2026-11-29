# AXIOM Platform — architecture

Status: approved product direction; implementation plan, not a claim that services are deployed.

## Product identity

- Brand: **AXIOM**
- Visual identity: black / charcoal surfaces with violet accents.
- Public website domain: `axiomvisual.com` (ownership and DNS must be verified before launch).
- Account system: one **AXIOM ID** shared by the website and AXIOM VISUALS.
- AXIOM VISUALS cosmetics catalog: capes, effects, phrases/titles, and crowns.
- AXIOM identity mark: a small violet crown with the exact word **AXIOM** beside the player's Minecraft nickname.

## Product boundaries

The existing repository contains several distinct products. Keep their responsibilities separate:

- **AXIOM CRAFT**: Android launcher for Minecraft: Java Edition.
- **AXIOM VISUALS**: client-side Fabric mod that renders cosmetic presentation in Minecraft.
- **AXIOM Platform**: website, account API, inventory, catalog, and payment-provider integration.
- **AXIOM ID**: the identity shared by the website and AXIOM VISUALS.

Do not make the Minecraft launcher responsible for payment processing. The website and backend own account and commerce workflows; the mod receives only the minimum short-lived authorization data needed to display the signed-in user's cosmetics.

## Core user journey

1. A player visits `https://axiomvisual.com`.
2. They register or sign in to AXIOM ID.
3. They browse cosmetics: capes, effects, phrases/titles, and crowns.
4. They obtain cosmetics through a supported grant or completed purchase.
5. They launch Minecraft and sign in to AXIOM VISUALS with the same AXIOM ID.
6. The mod requests the player's inventory and equipped cosmetics from the AXIOM API.
7. Other AXIOM VISUALS clients can verify the cosmetic/identity presentation and render the violet **AXIOM** crown mark next to the linked Minecraft nickname.

## Identity mark and multiplayer visibility

The crown is an AXIOM account identity mark, not a free-text nickname suffix.

- Render the compact violet crown and the literal label `AXIOM` beside the player's nickname.
- Only render it after the backend has verified the AXIOM ID session and the linked Minecraft profile.
- The client must not trust a locally editable config value or a user-supplied nickname as proof.
- Use a short-lived, signed identity ticket or another server-verifiable assertion. Never put a signing secret in the mod JAR.
- Other players can see the mark only when their client has AXIOM VISUALS (or another compatible renderer) and can validate the assertion. Vanilla Minecraft clients cannot be made to render this custom mark by a client-only mod.
- Do not collect Microsoft/Minecraft passwords or copy Minecraft session tokens. Use an official supported account-linking flow if one is available and approved.

## Suggested service layout

```
AXIOM Platform
├── web/                 # black/violet website, account pages, cosmetic store
├── api/                 # AXIOM ID, catalog, inventory, identity tickets
├── database/            # schema and migrations
└── integrations/
    └── payments/        # provider adapter; implement only after provider review
```

The first deployment target can be a lightweight web/API service on the user's existing laptop, subject to hardware, network, and uptime checks. Start with a small database and backups. Keep uploaded cosmetic assets outside the database; store metadata and asset references in it.

## Initial API contract

All endpoints are versioned under `/v1`.

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/auth/register` | Create AXIOM ID |
| POST | `/auth/login` | Sign in and issue session |
| POST | `/auth/refresh` | Rotate refresh session |
| POST | `/auth/logout` | Revoke current session |
| GET | `/me` | Current account profile |
| GET | `/cosmetics` | Active catalog, filterable by type |
| GET | `/me/inventory` | Cosmetics owned by current account |
| PUT | `/me/equipped` | Select owned cosmetics |
| POST | `/game/identity-ticket` | Issue short-lived ticket for a verified linked game profile |
| POST | `/payments/checkout` | Create provider checkout session (future; provider-dependent) |
| POST | `/payments/webhook/{provider}` | Verify provider event and grant an item idempotently (future) |

Never accept a client claim that a payment succeeded. Grant paid cosmetics only after verifying the provider's signed server-to-server event and checking its order/reference and amount. Do not store card numbers or CVVs.

## Initial data model

- `users`: AXIOM ID, normalized email, password hash, display name, status, timestamps.
- `sessions`: hashed refresh-token material, expiry, revocation, user reference.
- `linked_game_profiles`: verified Minecraft profile UUID and display name; no passwords or session tokens.
- `cosmetics`: catalog item, type, metadata, asset key, active state.
- `user_cosmetics`: ownership/grant ledger with unique user/item/source reference.
- `equipped_cosmetics`: selected cosmetic per slot.
- `payment_orders`: provider reference, amount in minor units, currency, state, idempotency key; no payment-card data.

Use parameterized queries, password hashing with Argon2id (or a maintained equivalent), rate limits on authentication, email verification, CSRF protection for cookie sessions, secure cookies, and audit logs for grants and payment events. Secrets belong in environment variables, never in Git.

## Payment provider gate

The requested provider has been referred to as RollyPay. No integration is implemented or promised yet. Before enabling checkout, verify directly with the provider:
- current legal entity / individual eligibility and country availability;
- merchant and age requirements;
- permitted digital goods and game cosmetics;
- fees, payout rules, refunds and chargebacks;
- official API, webhook signature verification, and test environment.

Do not assume that a provider removes legal or tax obligations. Keep checkout disabled until those checks are complete.

## Laptop hosting gate

Before exposing a service publicly, measure RAM, CPU, disk, operating system, internet upload speed, public reachability / CGNAT, router control, and expected uptime. Never expose the database or admin interface directly to the internet. Use HTTPS, firewall rules, backups, updates, and a tunnel or reverse proxy where appropriate.

## Delivery phases

1. Repository/API contract and data model.
2. Minimal API: health, catalog read, registration/login/session lifecycle.
3. Website shell and AXIOM ID pages.
4. Inventory and cosmetic equip endpoints.
5. AXIOM VISUALS sign-in and short-lived identity ticket validation.
6. Cosmetic rendering and multiplayer mark verification.
7. Payment provider integration after legal/API review.
8. Laptop deployment, HTTPS, backups, monitoring, and device testing.

## Explicit non-goals for the first milestone

- No real-money checkout until the provider is verified.
- No fake payment success or client-side ownership flags.
- No promise that vanilla clients see the AXIOM mark.
- No Microsoft password collection or Minecraft session-token storage.
- No claim that the website, API, or domain is deployed merely because files exist in this repository.

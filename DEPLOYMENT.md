# Full deployment: Netlify storefront + Render API/PostgreSQL

The app files are prepared for a split deployment:

- Netlify serves the storefront from the generated `netlify-publish/` folder.
- Render runs the Spring Boot API and managed PostgreSQL database from `render.yaml`.
- The API accepts requests from the Netlify origin configured in `FARM_FRONTEND_ORIGIN`.

## Before creating hosting resources

The Render blueprint uses the lowest paid plans for a persistent API and database: currently about **US$7/month** for the web service and **US$6/month** for PostgreSQL. Render's free Postgres expires after 30 days, so it is not suitable for real customer orders. Pricing and plan limits can change.

No Render resources have been created yet. Syncing `render.yaml` provisions the service and database and begins billing.

## Deployment steps

1. Put the app in a **private Git repository** connected to your Render account. Do not include the local `.env` file; it is ignored by Git.
2. In Render, create a Blueprint from that repository and approve the resources shown in `render.yaml`.
3. After Render gives the API a public HTTPS URL, set the Netlify environment variable `FARM_API_BASE_URL` to that URL (no trailing slash).
4. Deploy the Netlify site using the repository's `netlify.toml`. The build creates `netlify-publish/` and publishes only the storefront assets. It fails if `FARM_API_BASE_URL` is missing.
5. Test one order from the live site, then confirm it appears in the PostgreSQL tables.

The API's database migration runs on startup. The database URL and credentials stay in the hosting environment; they are not added to the published storefront.

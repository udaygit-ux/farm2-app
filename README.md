# Farm2 app with PostgreSQL orders

The Spring Boot server serves the existing PWA and saves order submissions to PostgreSQL. Customer order data is stored in `customer_orders` and its line items in `order_items`. The database is not exposed on a public port.

## Run it on Windows

1. Install Docker Desktop and start it.
2. In this folder, copy `.env.example` to `.env`.
3. Open `.env` and replace the sample database password with a long, random password.
4. In PowerShell, from this folder, run:

   ```powershell
   docker compose up --build
   ```

5. Open [http://localhost:8080](http://localhost:8080).

The first build downloads Java dependencies and the PostgreSQL image. On the first start, Flyway creates the order tables automatically. Orders remain in the named Docker volume `farm2_postgres_data` across restarts.

## Use the order form

Select products and quantities, enter the customer details and pickup/delivery choice, then press **Save order online**. After the app confirms the order number, use WhatsApp or email to contact the farm. The app calculates item and delivery totals on the server; it does not trust a total sent by the browser.

## View saved orders

Run:

```powershell
docker compose exec database psql -U farmapp -d farm2
```

Then query the recent orders:

```sql
SELECT id, created_at, customer_name, phone, fulfillment_method, total_amount
FROM customer_orders
ORDER BY created_at DESC;
```

To see line items:

```sql
SELECT o.id, o.created_at, i.product_name, i.quantity, i.unit,
       i.unit_price, i.line_total
FROM customer_orders o
JOIN order_items i ON i.order_id = o.id
ORDER BY o.created_at DESC, i.id;
```

If you changed `DB_USER` in `.env`, use that value instead of `farmapp` in the psql command.

## Important setup notes

- Keep `.env` private; it contains the database password. It is ignored by Git.
- The server price list in `OrderService.java` must be updated when the storefront prices in `index.html` change.
- This adds order storage, but no admin login or dashboard. Access the database only through your private server tools.
- For production, deploy the app and PostgreSQL on a host that supports Docker, configure a strong secret through the host's secret settings, use HTTPS, and keep the PostgreSQL port private.
## Netlify + separate Java/PostgreSQL host

The Netlify build publishes only the storefront files into `netlify-publish/`; it does not publish the Java source or the local `.env` file. Netlify needs an API URL before it will build, so it will stop rather than publish a storefront whose online-order button cannot reach the database API.

Before deploying the storefront, set this Netlify environment variable:

- `FARM_API_BASE_URL`: the public HTTPS base URL of the Spring Boot API, with no trailing slash.

The Netlify build settings are in `netlify.toml`. It runs `node scripts/build-netlify.mjs` and publishes `netlify-publish/`.

On the Docker host, configure:

- `SPRING_DATASOURCE_URL`: JDBC URL such as `jdbc:postgresql://HOST:PORT/DATABASE`
- `DB_USER` and `DB_PASSWORD`: credentials for that hosted PostgreSQL database
- `FARM_FRONTEND_ORIGIN`: `https://product-landing-page-27cad9.netlify.app`
- `PORT`: supplied by the host

The API applies the Flyway migration at startup. Keep the PostgreSQL database private and use a durable managed database for real orders. The server calculates order totals itself and only accepts requests from the configured Netlify origin.

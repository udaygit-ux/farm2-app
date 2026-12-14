import { copyFile, mkdir, writeFile } from "node:fs/promises";
import { dirname, resolve } from "node:path";
import { fileURLToPath } from "node:url";

const root = resolve(dirname(fileURLToPath(import.meta.url)), "..");
const output = resolve(root, "netlify-publish");
const apiBaseUrl = (process.env.FARM_API_BASE_URL || "").replace(/\/+$/, "");

if (!apiBaseUrl) {
  throw new Error("Set FARM_API_BASE_URL in Netlify to the public URL of the Farm2 API.");
}

await mkdir(output, { recursive: true });
for (const name of ["index.html", "manifest.webmanifest", "sw.js", "icon-192.png", "icon-512.png"]) {
  await copyFile(resolve(root, name), resolve(output, name));
}
await writeFile(resolve(output, "api-config.js"),
  "window.FARM_API_BASE_URL = " + JSON.stringify(apiBaseUrl) + ";\n",
  "utf8");
console.log("Built the Netlify storefront for " + apiBaseUrl);
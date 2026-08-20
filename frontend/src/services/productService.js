import api, { tryApi } from "./api";
import { MOCK_PRODUCTS } from "../data/mockProducts";
import { normalizeProduct } from "../utils/format";

function asList(payload) {
  if (Array.isArray(payload)) return payload;
  if (Array.isArray(payload?.content)) return payload.content;
  if (Array.isArray(payload?.data)) return payload.data;
  return [];
}

export async function fetchProducts() {
  const result = await tryApi(
    () => api.get("/api/products"),
    () => MOCK_PRODUCTS
  );

  const list = result.fromApi
    ? asList(result.data).map((item, index) => normalizeProduct(item, index))
    : MOCK_PRODUCTS;

  return {
    products: list.filter(Boolean),
    fromApi: result.fromApi && list.length > 0,
    error: result.fromApi ? null : result.error,
  };
}

export async function fetchProductById(id) {
  const result = await tryApi(
    () => api.get(`/api/products/${id}`),
    () => MOCK_PRODUCTS.find((item) => item.id === String(id)) || null
  );

  if (result.fromApi && result.data) {
    return {
      product: normalizeProduct(result.data),
      fromApi: true,
      error: null,
    };
  }

  const mock = MOCK_PRODUCTS.find((item) => item.id === String(id)) || null;
  return { product: mock, fromApi: false, error: mock ? null : "Product not found" };
}

export async function placeOrder(payload) {
  return tryApi(
    () => api.post("/api/orders", payload),
    () => payload
  );
}

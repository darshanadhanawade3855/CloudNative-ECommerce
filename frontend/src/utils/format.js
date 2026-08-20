export function formatINR(value) {
  const amount = Number(value) || 0;
  return new Intl.NumberFormat("en-IN", {
    style: "currency",
    currency: "INR",
    maximumFractionDigits: 0,
  }).format(amount);
}

export function calcDiscount(price, oldPrice) {
  if (!oldPrice || oldPrice <= price) return 0;
  return Math.round(((oldPrice - price) / oldPrice) * 100);
}

export function generateOrderId() {
  return `BC${Date.now().toString().slice(-8)}`;
}

export function estimatedDeliveryDate(days = 5) {
  const date = new Date();
  date.setDate(date.getDate() + days);
  return date.toLocaleDateString("en-IN", {
    day: "numeric",
    month: "short",
    year: "numeric",
  });
}

export function formatDate(iso) {
  return new Date(iso).toLocaleDateString("en-IN", {
    day: "numeric",
    month: "short",
    year: "numeric",
  });
}

export function slugify(value) {
  return String(value || "")
    .toLowerCase()
    .trim();
}

export function normalizeProduct(raw, index = 0) {
  if (!raw) return null;
  const price = Number(raw.price) || 0;
  const oldPrice = Number(raw.oldPrice || raw.old_price) || Math.round(price * 1.3);
  const discount = Number(raw.discount) || calcDiscount(price, oldPrice);
  return {
    id: String(raw.id ?? index + 1),
    name: raw.name || "Untitled product",
    category: raw.category || "Fashion",
    description:
      raw.description ||
      "A thoughtfully made piece for everyday living.",
    price,
    oldPrice,
    discount,
    rating: Number(raw.rating) || 4.5,
    reviews: Number(raw.reviews) || 24,
    stock: Number(raw.stock ?? raw.quantity ?? 10),
    isNew: Boolean(raw.isNew),
    isTrending: Boolean(raw.isTrending),
    details: raw.details || {
      material: "Premium finish",
      color: "As shown",
      dimensions: "Standard",
    },
  };
}

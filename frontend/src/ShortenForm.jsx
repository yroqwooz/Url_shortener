import { useState } from "react";

export default function ShortenForm() {
  const [url, setUrl] = useState("");
  const [shortUrl, setShortUrl] = useState(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!url.trim()) {
      alert("Введите ссылку");
      return;
    }

    setLoading(true);
    try {
      const res = await fetch("/api/url/shorten", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ originalUrl: url }),
      });

      console.log("Status:", res.status);
      console.log("Headers:", res.headers.get("content-type"));

      if (!res.ok) {
        const text = await res.text();
        alert("Ошибка: " + text);
        return;
      }

      const contentType = res.headers.get("content-type") || "";
      let short;

      if (contentType.includes("application/json")) {
        const data = await res.json();
        short = data.shortUrl || data.short || null;
      } else {
        const text = await res.text();
        short = text;
        if (short && !short.startsWith("http")) {
          short = `${window.location.origin}/${short}`;
        }
      }

      setShortUrl(short);
    } catch (err) {
      console.error(err);
      alert("Ошибка соединения с сервером");
    } finally {
      setLoading(false);
    }
  };


  return (
      <div>
        <form onSubmit={handleSubmit}>
          <input
              type="text"
              value={url}
              onChange={(e) => setUrl(e.target.value)}
              placeholder="Введите ссылку"
              style={{ width: 400 }}
          />
          <button type="submit" disabled={loading}>
            {loading ? "Сокращаем..." : "Сократить"}
          </button>
        </form>

        {shortUrl && (
            <p>
              Ваша короткая ссылка:{" "}
              <a href={shortUrl} target="_blank" rel="noopener noreferrer">
                {shortUrl}
              </a>
            </p>
        )}
      </div>
  );
}

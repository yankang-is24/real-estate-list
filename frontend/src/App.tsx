import { useEffect, useState } from "react";

function App() {
  const [properties, setProperties] = useState<any[]>([]);
  const [loading, setLoading] = useState(true);
  const API = "http://localhost:8080/api";

  useEffect(() => {
    fetch(API + "/properties")
      .then((response) => response.json())
      .then((data: any) => {
        // @ts-ignore
        setProperties(data);
      })
      .catch((err: any) => {
        console.error("failed to load properties", err);
      })
      .finally(() => setLoading(false));
  }, []);

  const grouped: any = {};
  properties.forEach((item: any) => {
    // @ts-ignore
    const key = item.street + ", " + item.city;
    if (!grouped[key]) {
      grouped[key] = [];
    }
    grouped[key].push(item);
  });

  return (
    <main className="app-container">
      <h1>Real Estate Properties</h1>
      {loading && <p>Loading properties...</p>}
      {!loading && (
        <div className="groups">
          {Object.keys(grouped).map((address, groupIndex) => (
            <section className="property-group" key={groupIndex}>
              <h2>{address}</h2>
              <ul>
                {grouped[address].map((property: any, index: number) => (
                  <li key={index} onClick={() => console.log(property.id)}>
                    <strong>{property.title}</strong>
                    <span>${Number(property.price).toLocaleString()}</span>
                    <span>{property.ownerEmail}</span>
                  </li>
                ))}
              </ul>
            </section>
          ))}
        </div>
      )}
    </main>
  );
}

export default App;

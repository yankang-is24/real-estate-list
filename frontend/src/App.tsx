import { useEffect, useMemo, useState } from "react";
import { PropertyGroup } from "./components/PropertyGroup";
import { Property } from "./types";

type GroupedProperties = Record<string, Property[]>;

function groupByAddress(properties: Property[]): GroupedProperties {
  return properties.reduce<GroupedProperties>((acc, property) => {
    const address = `${property.street}, ${property.city}`;
    if (!acc[address]) {
      acc[address] = [];
    }
    acc[address].push(property);
    return acc;
  }, {});
}

function App() {
  const [properties, setProperties] = useState<Property[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    async function loadProperties() {
      try {
        const response = await fetch("/api/properties");
        if (!response.ok) {
          throw new Error(`Failed to fetch properties: ${response.status}`);
        }
        const data: Property[] = await response.json();
        setProperties(data);
      } catch (e) {
        const message = e instanceof Error ? e.message : "Unknown error";
        setError(message);
      } finally {
        setLoading(false);
      }
    }

    loadProperties();
  }, []);

  const grouped = useMemo(() => groupByAddress(properties), [properties]);

  return (
    <main className="app-container">
      <h1>Real Estate Properties</h1>
      {loading && <p>Loading properties...</p>}
      {!loading && error && <p className="error">{error}</p>}
      {!loading && !error && (
        <div className="groups">
          {Object.entries(grouped).map(([address, items]) => (
            <PropertyGroup key={address} address={address} properties={items} />
          ))}
        </div>
      )}
    </main>
  );
}

export default App;

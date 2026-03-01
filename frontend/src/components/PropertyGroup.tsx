import { Property } from "../types";

interface PropertyGroupProps {
  address: string;
  properties: Property[];
}

export function PropertyGroup({ address, properties }: PropertyGroupProps) {
  return (
    <section className="property-group">
      <h2>{address}</h2>
      <ul>
        {properties.map((property) => (
          <li key={property.id}>
            <strong>{property.title}</strong>
            <span>${property.price.toLocaleString()}</span>
            <span>{property.ownerEmail}</span>
          </li>
        ))}
      </ul>
    </section>
  );
}

package dev.zarr.zarrjava.v3;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class ConsolidatedMetadata {
  @JsonProperty("kind")
  public String kind;

  @JsonProperty("must_understand")
  public boolean mustUnderstand;

  // Use Map for nested metadata content; adjust type if you have a schema.
  @JsonProperty("metadata")
  public Map<String, Object> metadata;
}
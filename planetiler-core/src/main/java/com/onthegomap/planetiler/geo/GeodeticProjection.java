package com.onthegomap.planetiler.geo;

/**
 * EPSG:4326 geodetic plate carrée projection where X maps linearly to longitude and Y maps linearly to latitude.
 */
public final class GeodeticProjection implements TileProjection {

  @Override
  public double lonToWorldX(double longitude) {
    return (longitude + 180d) / 360d;
  }

  @Override
  public double latToWorldY(double latitude) {
    return (90d - latitude) / 180d;
  }

  @Override
  public double worldXToLon(double x) {
    return x * 360d - 180d;
  }

  @Override
  public double worldYToLat(double y) {
    return 90d - y * 180d;
  }
}



package com.onthegomap.planetiler.geo;

/**
 * EPSG:3857 Web Mercator tile projection implementation.
 */
public final class WebMercatorProjection implements TileProjection {

  private static final double RADIANS_PER_DEGREE = Math.PI / 180;
  private static final double DEGREES_PER_RADIAN = 180 / Math.PI;
  private static final double MAX_LAT = worldYToLatInternal(-0.1);
  private static final double MIN_LAT = worldYToLatInternal(1.1);

  @Override
  public double lonToWorldX(double longitude) {
    return (longitude + 180) / 360;
  }

  @Override
  public double latToWorldY(double latitude) {
    if (latitude <= MIN_LAT) {
      return 1.1;
    }
    if (latitude >= MAX_LAT) {
      return -0.1;
    }
    double sin = Math.sin(latitude * RADIANS_PER_DEGREE);
    return 0.5 - 0.25 * Math.log((1 + sin) / (1 - sin)) / Math.PI;
  }

  @Override
  public double worldXToLon(double x) {
    return x * 360 - 180;
  }

  @Override
  public double worldYToLat(double y) {
    return worldYToLatInternal(y);
  }

  private static double worldYToLatInternal(double y) {
    double n = Math.PI - 2 * Math.PI * y;
    return DEGREES_PER_RADIAN * Math.atan(0.5 * (Math.exp(n) - Math.exp(-n)));
  }
}



package com.onthegomap.planetiler.geo;

import org.locationtech.jts.geom.CoordinateSequence;
import org.locationtech.jts.geom.Envelope;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.impl.PackedCoordinateSequence;
import org.locationtech.jts.geom.util.GeometryTransformer;

/**
 * Pluggable tile projection for converting between latitude/longitude and normalized world coordinates.
 * World coordinates are normalized to [0,1] in both axes where northwest is (0,0) and southeast is (1,1).
 */
public interface TileProjection {

  double lonToWorldX(double longitude);

  double latToWorldY(double latitude);

  double worldXToLon(double x);

  double worldYToLat(double y);

  default Geometry latLonToWorld(Geometry geom) {
    return new GeometryTransformer() {
      @Override
      protected CoordinateSequence transformCoordinates(CoordinateSequence coords, Geometry parent) {
        CoordinateSequence copy = new PackedCoordinateSequence.Double(coords.size(), 2, 0);
        for (int i = 0; i < coords.size(); i++) {
          copy.setOrdinate(i, 0, lonToWorldX(coords.getX(i)));
          copy.setOrdinate(i, 1, latToWorldY(coords.getY(i)));
        }
        return copy;
      }
    }.transform(geom);
  }

  default Geometry worldToLatLon(Geometry geom) {
    return new GeometryTransformer() {
      @Override
      protected CoordinateSequence transformCoordinates(CoordinateSequence coords, Geometry parent) {
        CoordinateSequence copy = new PackedCoordinateSequence.Double(coords.size(), 2, 0);
        for (int i = 0; i < coords.size(); i++) {
          copy.setOrdinate(i, 0, worldXToLon(coords.getX(i)));
          copy.setOrdinate(i, 1, worldYToLat(coords.getY(i)));
        }
        return copy;
      }
    }.transform(geom);
  }

  default Envelope toWorldBounds(Envelope lonLatBounds) {
    return new Envelope(
      lonToWorldX(lonLatBounds.getMinX()),
      lonToWorldX(lonLatBounds.getMaxX()),
      latToWorldY(lonLatBounds.getMinY()),
      latToWorldY(lonLatBounds.getMaxY())
    );
  }

  default Envelope toLatLonBounds(Envelope worldBounds) {
    return new Envelope(
      worldXToLon(worldBounds.getMinX()),
      worldXToLon(worldBounds.getMaxX()),
      worldYToLat(worldBounds.getMinY()),
      worldYToLat(worldBounds.getMaxY())
    );
  }
}



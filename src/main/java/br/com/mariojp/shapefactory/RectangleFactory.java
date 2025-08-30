package br.com.mariojp.shapefactory;

import java.awt.*;
import java.awt.geom.Rectangle2D;

public class RectangleFactory implements ShapeFactory {

    @Override
    public Shape createShape(Double x, Double y, Double width, Double height) {
        return new Rectangle2D.Double(x, y, width, height);
    }

}

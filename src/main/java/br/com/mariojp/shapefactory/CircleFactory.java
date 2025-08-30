package br.com.mariojp.shapefactory;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class CircleFactory implements ShapeFactory {

    @Override
    public Shape createShape(Double x, Double y, Double width, Double height) {
        return new Ellipse2D.Double(x, y, width, height);
    }

}

package de.ambertation.wunderlib.ui.layout.components.input;

import de.ambertation.wunderlib.ui.layout.values.Rectangle;
import java.util.Optional;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.input.MouseButtonEvent;

@Environment(EnvType.CLIENT)
public interface RelativeContainerEventHandler extends ContainerEventHandler {
    Rectangle getInputBounds();

    default Optional<GuiEventListener> getChildAt(double d, double e) {
        Rectangle r = getInputBounds();
        return ContainerEventHandler.super.getChildAt(d, e);
    }

    default boolean mouseClicked(MouseButtonEvent event, boolean bl) {
        if (getFocused() != null) {
            //getFocused().mouseClicked(event, bl);
        }
        Rectangle r = getInputBounds();
        MouseButtonEvent offsetEvent = new MouseButtonEvent(
            event.x() - r.left,
            event.y() - r.top,
            event.buttonInfo()
        );
        return ContainerEventHandler.super.mouseClicked(offsetEvent, bl);
    }

    default boolean mouseReleased(MouseButtonEvent event) {
        Rectangle r = getInputBounds();
        MouseButtonEvent offsetEvent = new MouseButtonEvent(
            event.x() - r.left,
            event.y() - r.top,
            event.buttonInfo()
        );
        return ContainerEventHandler.super.mouseReleased(offsetEvent);
    }

    default boolean mouseDragged(
        MouseButtonEvent event,
        double deltaX,
        double deltaY
    ) {
        Rectangle r = getInputBounds();
        MouseButtonEvent offsetEvent = new MouseButtonEvent(
            event.x() - r.left,
            event.y() - r.top,
            event.buttonInfo()
        );
        return ContainerEventHandler.super.mouseDragged(
            offsetEvent,
            deltaX,
            deltaY
        );
    }

    default boolean mouseScrolled(double d, double e, double f, double g) {
        Rectangle r = getInputBounds();
        return ContainerEventHandler.super.mouseScrolled(
            d - r.left,
            e - r.top,
            f,
            g
        );
    }

    default boolean isMouseOver(double x, double y) {
        Rectangle r = getInputBounds();
        boolean res = false;
        for (GuiEventListener c : children()) {
            res |= c.isMouseOver(x - r.left, y - r.top);
        }

        return res || r.contains(x, y);
    }
}

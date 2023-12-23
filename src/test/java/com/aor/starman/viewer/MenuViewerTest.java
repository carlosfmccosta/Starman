package com.aor.starman.viewer;


import com.aor.starman.gui.GUI;
import com.aor.starman.model.Position;
import com.aor.starman.model.menu.Menu;
import com.aor.starman.viewer.menu.MenuViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

public class MenuViewerTest {
    private MenuViewer viewer;
    private GUI gui;
    private Menu menu;

    @BeforeEach
    void setUp() {
        menu = Mockito.mock(Menu.class);
        viewer = new MenuViewer(menu);
        gui = Mockito.mock(GUI.class);
    }

    @Test
    void drawMenuWithTitleAndEntries() {
        when(menu.getNumberEntries()).thenReturn(3);
        when(menu.getEntry(0)).thenReturn("Option 1");
        when(menu.getEntry(1)).thenReturn("Option 2");
        when(menu.getEntry(2)).thenReturn("Option 3");
        when(menu.isSelected(anyInt())).thenReturn(false);

        viewer.drawElements(gui);

        verify(gui, times(1)).drawText(new Position(2, 5), "BOWIE THE STARMAN", "#FFFFFF");

        verify(gui, times(1)).drawText(new Position(5, 7), "Option 1", "#FFFFFF");
        verify(gui, times(1)).drawText(new Position(5, 8), "Option 2", "#FFFFFF");
        verify(gui, times(1)).drawText(new Position(5, 9), "Option 3", "#FFFFFF");
    }

    @Test
    void drawMenuWithSelectedEntryHighlighted() {
        when(menu.getNumberEntries()).thenReturn(3);
        when(menu.getEntry(0)).thenReturn("Option 1");
        when(menu.getEntry(1)).thenReturn("Option 2");
        when(menu.getEntry(2)).thenReturn("Option 3");
        when(menu.isSelected(0)).thenReturn(false);
        when(menu.isSelected(1)).thenReturn(true);
        when(menu.isSelected(2)).thenReturn(false);

        viewer.drawElements(gui);

        verify(gui, times(1)).drawText(new Position(5, 7), "Option 1", "#FFFFFF");
        verify(gui, times(1)).drawText(new Position(5, 8), "Option 2", "#FFD700");
        verify(gui, times(1)).drawText(new Position(5, 9), "Option 3", "#FFFFFF");
    }
}
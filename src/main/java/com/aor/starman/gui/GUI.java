package com.aor.starman.gui;

import java.io.IOException;
import com.aor.starman.model.Position;

public interface GUI {
    ACTION getNextAction() throws IOException;

    void drawStarman(Position position);

    void drawWall(Position position);

    void drawHunter(Position position);

    void drawGuardian(Position position);

    void drawStar(Position position);

    void drawHeart(Position position);

    void drawBullet(Position position);

    void drawText(Position position, String text, String color);

    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    enum ACTION {UP, RIGHT, DOWN, LEFT, W, A, S, D, NONE, QUIT, SELECT}
}

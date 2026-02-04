package election.SlipLayout;

import java.awt.Rectangle;
import java.util.List;

public class SlipLayout {
    public static final int BASE_WIDTH_X_1=70;
    public static final int BASE_WIDTH_X_2=686;
    public static final int BASE_HEIGHT_X_1=156;
    public static final int VERTICAL_GAP_Y=124;
    public static final int BOX_WIDTH=480;
    public static final int BOX_HEIGHT=164;

    // 8 slots (x, y, width, height)
    public static final List<Rectangle> SLOTS = List.of(

            // Row 1
            new Rectangle(BASE_WIDTH_X_1, BASE_HEIGHT_X_1, BOX_WIDTH, BOX_HEIGHT),
            new Rectangle(BASE_WIDTH_X_2, BASE_HEIGHT_X_1, BOX_WIDTH,BOX_HEIGHT ),

            // Row 2
            new Rectangle(BASE_WIDTH_X_1, BASE_HEIGHT_X_1*3+VERTICAL_GAP_Y, BOX_WIDTH, BOX_HEIGHT),
            new Rectangle(BASE_WIDTH_X_2, BASE_HEIGHT_X_1*3+VERTICAL_GAP_Y, BOX_WIDTH, BOX_HEIGHT),

            // Row 3
            new Rectangle(BASE_WIDTH_X_1, BASE_HEIGHT_X_1*5+VERTICAL_GAP_Y*2, BOX_WIDTH, BOX_HEIGHT),
            new Rectangle(BASE_WIDTH_X_2, BASE_HEIGHT_X_1*5+VERTICAL_GAP_Y*2, BOX_WIDTH, BOX_HEIGHT),

            // Row 4
            new Rectangle(BASE_WIDTH_X_1, BASE_HEIGHT_X_1*8+VERTICAL_GAP_Y*2-30, BOX_WIDTH, BOX_HEIGHT),
            new Rectangle(BASE_WIDTH_X_2, BASE_HEIGHT_X_1*8+VERTICAL_GAP_Y*2-30, BOX_WIDTH, BOX_HEIGHT)
    );
}



/*
public static final int BASE_WIDTH_X_1=143;
    public static final int BASE_WIDTH_X_2=1381;
    public static final int BASE_HEIGHT_X_1=312;
    public static final int VERTICAL_GAP_Y=248;

    // 8 slots (x, y, width, height)
    public static final List<Rectangle> SLOTS = List.of(

            // Row 1
            new Rectangle(BASE_WIDTH_X_1, BASE_HEIGHT_X_1, 950, 330),
            new Rectangle(BASE_WIDTH_X_2, BASE_HEIGHT_X_1, 950, 330),

            // Row 2
            new Rectangle(BASE_WIDTH_X_1, BASE_HEIGHT_X_1*3+VERTICAL_GAP_Y, 950, 330),
            new Rectangle(BASE_WIDTH_X_2, BASE_HEIGHT_X_1*3+VERTICAL_GAP_Y, 950, 330),

            // Row 3
            new Rectangle(BASE_WIDTH_X_1, BASE_HEIGHT_X_1*5+VERTICAL_GAP_Y*2-4, 950, 330),
            new Rectangle(BASE_WIDTH_X_2, BASE_HEIGHT_X_1*5+VERTICAL_GAP_Y*2-4, 950, 330),

            // Row 4
            new Rectangle(BASE_WIDTH_X_1, BASE_HEIGHT_X_1*8+VERTICAL_GAP_Y*2-60, 950, 330),
            new Rectangle(BASE_WIDTH_X_2, BASE_HEIGHT_X_1*8+VERTICAL_GAP_Y*2-60, 950, 330)
    );


*/


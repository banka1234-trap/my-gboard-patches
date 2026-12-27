package app.template.extension;

import android.inputmethodservice.InputMethodService;
import android.view.Window;

public class NoAnim {
    public static void apply(InputMethodService ime) {
        Window w = ime.getWindow().getWindow();
        if (w != null) w.setWindowAnimations(0);
    }
}

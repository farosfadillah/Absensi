package id.faros.absensi;

import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;

public class DashboardItem {
    private final String title;
    private final int iconRes;
    private final int colorRes;
    private final Class<?> destinationActivity;

    public DashboardItem(String title, @DrawableRes int iconRes, @ColorRes int colorRes, Class<?> destinationActivity) {
        this.title = title;
        this.iconRes = iconRes;
        this.colorRes = colorRes;
        this.destinationActivity = destinationActivity;
    }

    public String getTitle() {
        return title;
    }

    public int getIconRes() {
        return iconRes;
    }

    public int getColorRes() {
        return colorRes;
    }

    public Class<?> getDestinationActivity() {
        return destinationActivity;
    }
}

package anywheresoftware.b4a.agraham.dialogs;

import android.app.AlertDialog;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.support.v4.media.TransportMediator;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsoluteLayout;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.TimePicker;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.Msgbox;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.keywords.DateTime;
import anywheresoftware.b4a.keywords.constants.Colors;
import anywheresoftware.b4a.objects.SimpleListAdapter;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.NoSuchElementException;
import org.apache.commons.net.ftp.FTPReply;

@BA.ActivityObject
@BA.Version(2.92f)
@BA.Author("Andrew Graham")
@BA.ShortName("InputDialog")
/* loaded from: classes.dex */
public class InputDialog {
    public static final int INPUT_TYPE_DECIMAL_NUMBERS = 12290;
    public static final int INPUT_TYPE_NONE = 0;
    public static final int INPUT_TYPE_NUMBERS = 2;
    public static final int INPUT_TYPE_PHONE = 3;
    public static final int INPUT_TYPE_TEXT = 1;
    private static final double version = 2.92d;
    private int response;
    private String input = "";
    private boolean password = false;
    private int inputtype = 1;
    private String hint = "";
    private int hintcolor = Colors.DarkGray;

    public void LIBRARY_DOC() {
    }

    public int Show(String message, String title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(ba.context).create();
        float diptopx = ba.context.getResources().getDisplayMetrics().density;
        int dps20 = (int) (20.0f * diptopx);
        int dps10 = (int) (10.0f * diptopx);
        LinearLayout linearLayout = new LinearLayout(ba.context);
        LinearLayout.LayoutParams lparams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setLayoutParams(lparams);
        linearLayout.setOrientation(1);
        TextView text = new TextView(ba.context);
        LinearLayout.LayoutParams tparams = new LinearLayout.LayoutParams(-2, -2);
        tparams.setMargins(dps20, 0, dps10, 0);
        text.setLayoutParams(tparams);
        text.setGravity(3);
        text.setText(message);
        linearLayout.addView(text);
        EditText edit = new EditText(ba.context);
        LinearLayout.LayoutParams eparams = new LinearLayout.LayoutParams(-1, -2);
        eparams.setMargins(dps10, 0, dps10, 0);
        edit.setLayoutParams(eparams);
        edit.setGravity(7);
        edit.setHorizontallyScrolling(true);
        edit.setText(this.input);
        edit.setInputType(this.inputtype);
        if (this.password) {
            edit.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else {
            edit.setTransformationMethod(null);
        }
        if (this.hint != "") {
            edit.setHint(this.hint);
            edit.setHintTextColor(this.hintcolor);
        }
        linearLayout.addView(edit);
        alertDialogCreate.setView(linearLayout);
        Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
        alertDialogCreate.setTitle(title);
        if (Positive.length() > 0) {
            alertDialogCreate.setButton(-1, Positive, dr);
        }
        if (Negative.length() > 0) {
            alertDialogCreate.setButton(-2, Negative, dr);
        }
        if (Cancel.length() > 0) {
            alertDialogCreate.setButton(-3, Cancel, dr);
        }
        if (icon != null) {
            Drawable bd = new BitmapDrawable(icon);
            alertDialogCreate.setIcon(bd);
        }
        Msgbox.msgbox(alertDialogCreate, false);
        this.input = edit.getText().toString();
        this.response = dr.res;
        Msgbox.sendCloseMyLoopMessage();
        Msgbox.waitForMessage(false, true);
        InputMethodManager imm = (InputMethodManager) BA.applicationContext.getSystemService("input_method");
        imm.hideSoftInputFromWindow(ba.vg.getWindowToken(), 0);
        return dr.res;
    }

    public double getVersion() {
        return version;
    }

    public void setInput(String value) {
        this.input = value;
    }

    public String getInput() {
        return this.input;
    }

    public int getInputType() {
        return this.inputtype;
    }

    public void setInputType(int inputtype) {
        this.inputtype = inputtype;
    }

    public boolean getPasswordMode() {
        return this.password;
    }

    public void setPasswordMode(boolean value) {
        this.password = value;
    }

    public int getResponse() {
        return this.response;
    }

    public String getHint() {
        return this.hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public int getHintColor() {
        return this.hintcolor;
    }

    public void setHintColor(int hintcolor) {
        this.hintcolor = hintcolor;
    }

    @BA.ActivityObject
    @BA.ShortName("DateDialog")
    public static class DateDialog {
        private int day;
        private int month;
        private int response;
        private boolean showcalendar = true;
        private int year;

        public int Show(String Message, String Title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(ba.context).create();
            float diptopx = ba.context.getResources().getDisplayMetrics().density;
            int dps20 = (int) (20.0f * diptopx);
            int dps10 = (int) (10.0f * diptopx);
            LinearLayout linearLayout = new LinearLayout(ba.context);
            LinearLayout.LayoutParams lparams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setLayoutParams(lparams);
            linearLayout.setOrientation(1);
            TextView text = new TextView(ba.context);
            LinearLayout.LayoutParams tparams = new LinearLayout.LayoutParams(-2, -2);
            tparams.setMargins(dps20, 0, dps10, 0);
            text.setLayoutParams(tparams);
            text.setGravity(3);
            text.setText(Message);
            linearLayout.addView(text);
            DatePicker dp = new DatePicker(ba.context);
            dp.updateDate(this.year, this.month, this.day);
            linearLayout.addView(dp);
            alertDialogCreate.setView(linearLayout);
            try {
                dp.getClass().getMethod("setCalendarViewShown", Boolean.TYPE).invoke(dp, Boolean.valueOf(this.showcalendar));
            } catch (Exception e) {
            }
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            alertDialogCreate.setTitle(Title);
            if (Positive.length() > 0) {
                alertDialogCreate.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                alertDialogCreate.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                alertDialogCreate.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                Drawable bd = new BitmapDrawable(icon);
                alertDialogCreate.setIcon(bd);
            }
            Msgbox.msgbox(alertDialogCreate, false);
            dp.clearFocus();
            this.year = dp.getYear();
            this.month = dp.getMonth();
            this.day = dp.getDayOfMonth();
            this.response = dr.res;
            return dr.res;
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public int getYear() {
            return this.year;
        }

        public void setYear(int year) {
            this.year = year;
        }

        public int getMonth() {
            return this.month + 1;
        }

        public void setMonth(int month) {
            this.month = month - 1;
        }

        public int getDayOfMonth() {
            return this.day;
        }

        public void setDayOfMonth(int day) {
            this.day = day;
        }

        public void SetDate(int dayofmonth, int month, int year) {
            this.day = dayofmonth;
            this.month = month - 1;
            this.year = year;
        }

        public long getDateTicks() {
            return new GregorianCalendar(this.year, this.month, this.day, 0, 0).getTimeInMillis();
        }

        public void setDateTicks(long ticks) {
            this.day = DateTime.GetDayOfMonth(ticks);
            this.month = DateTime.GetMonth(ticks) - 1;
            this.year = DateTime.GetYear(ticks);
        }

        public int getResponse() {
            return this.response;
        }

        public boolean getShowCalendar() {
            return this.showcalendar;
        }

        public void setShowCalendar(boolean flag) {
            this.showcalendar = flag;
        }
    }

    @BA.ActivityObject
    @BA.ShortName("TimeDialog")
    public static class TimeDialog {
        private int hour;
        private boolean hours24;
        private int minute;
        private int response;

        public int Show(String Message, String Title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(ba.context).create();
            float diptopx = ba.context.getResources().getDisplayMetrics().density;
            int dps20 = (int) (20.0f * diptopx);
            int dps10 = (int) (10.0f * diptopx);
            LinearLayout linearLayout = new LinearLayout(ba.context);
            LinearLayout.LayoutParams lparams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setLayoutParams(lparams);
            linearLayout.setOrientation(1);
            TextView text = new TextView(ba.context);
            LinearLayout.LayoutParams tparams = new LinearLayout.LayoutParams(-2, -2);
            tparams.setMargins(dps20, 0, dps10, 0);
            text.setLayoutParams(tparams);
            text.setGravity(3);
            text.setText(Message);
            linearLayout.addView(text);
            TimePicker tp = new TimePicker(ba.context);
            tp.setIs24HourView(Boolean.valueOf(this.hours24));
            tp.setCurrentHour(Integer.valueOf(this.hour));
            tp.setCurrentMinute(Integer.valueOf(this.minute));
            linearLayout.addView(tp);
            alertDialogCreate.setView(linearLayout);
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            alertDialogCreate.setTitle(Title);
            if (Positive.length() > 0) {
                alertDialogCreate.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                alertDialogCreate.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                alertDialogCreate.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                Drawable bd = new BitmapDrawable(icon);
                alertDialogCreate.setIcon(bd);
            }
            Msgbox.msgbox(alertDialogCreate, false);
            tp.clearFocus();
            this.hour = tp.getCurrentHour().intValue();
            this.minute = tp.getCurrentMinute().intValue();
            this.response = dr.res;
            return dr.res;
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public int getHour() {
            return this.hour;
        }

        public void setHour(int hour) {
            this.hour = hour;
        }

        public int getMinute() {
            return this.minute;
        }

        public void setMinute(int minute) {
            this.minute = minute;
        }

        public boolean getIs24Hours() {
            return this.hours24;
        }

        public void setIs24Hours(boolean is24hours) {
            this.hours24 = is24hours;
        }

        public long getTimeTicks() {
            return new GregorianCalendar(0, 0, 0, this.hour, this.minute).getTimeInMillis();
        }

        public void setTimeTicks(long ticks) {
            this.hour = DateTime.GetHour(ticks);
            this.minute = DateTime.GetMinute(ticks);
        }

        public void SetTime(int hour, int minutes, boolean hours24) {
            this.hour = hour;
            this.minute = minutes;
            this.hours24 = hours24;
        }

        public int getResponse() {
            return this.response;
        }
    }

    @BA.ActivityObject
    @BA.ShortName("ColorDialog")
    public static class ColorDialog {
        private int blue;
        private int green;
        private int red;
        private int response;

        /* JADX INFO: Access modifiers changed from: private */
        public GradientDrawable getColor(int color, float radius) {
            GradientDrawable gd = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{color, color});
            gd.setCornerRadius(radius);
            return gd;
        }

        public int Show(String title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(ba.context).create();
            float diptopx = ba.context.getResources().getDisplayMetrics().density;
            int dps20 = (int) (20.0f * diptopx);
            int dps10 = (int) (10.0f * diptopx);
            final int dps05 = (int) (5.0f * diptopx);
            LinearLayout linearLayout = new LinearLayout(ba.context);
            LinearLayout.LayoutParams lparams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setLayoutParams(lparams);
            linearLayout.setOrientation(1);
            final TextView ctext = new TextView(ba.context);
            LinearLayout.LayoutParams cparams = new LinearLayout.LayoutParams(-1, -1);
            cparams.setMargins(dps20, dps10, dps20, dps20);
            cparams.height = dps20 * 2;
            ctext.setLayoutParams(cparams);
            ctext.setBackgroundDrawable(getColor(Color.argb(255, this.red, this.green, this.blue), dps05));
            linearLayout.addView(ctext);
            final TextView rtext = new TextView(ba.context);
            LinearLayout.LayoutParams tparams = new LinearLayout.LayoutParams(-2, -2);
            tparams.setMargins(dps20, 0, dps20, 0);
            rtext.setLayoutParams(tparams);
            rtext.setGravity(3);
            rtext.setText(Integer.toString(this.red));
            linearLayout.addView(rtext);
            SeekBar sred = new SeekBar(ba.context);
            sred.setMax(255);
            sred.setProgress(this.red);
            sred.setBackgroundDrawable(getColor(-65536, dps05));
            LinearLayout.LayoutParams rparams = new LinearLayout.LayoutParams(-1, -2);
            rparams.setMargins(dps10, dps10, dps10, dps10);
            sred.setLayoutParams(rparams);
            linearLayout.addView(sred);
            sred.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.ColorDialog.1
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    ColorDialog.this.red = progress;
                    rtext.setText(Integer.toString(progress));
                    ctext.setBackgroundDrawable(ColorDialog.this.getColor(Color.argb(255, ColorDialog.this.red, ColorDialog.this.green, ColorDialog.this.blue), dps05));
                }
            });
            final TextView gtext = new TextView(ba.context);
            gtext.setLayoutParams(tparams);
            gtext.setGravity(3);
            gtext.setText(Integer.toString(this.green));
            linearLayout.addView(gtext);
            SeekBar sgreen = new SeekBar(ba.context);
            sgreen.setMax(255);
            sgreen.setProgress(this.green);
            sgreen.setBackgroundDrawable(getColor(Colors.Green, dps05));
            sgreen.setLayoutParams(rparams);
            linearLayout.addView(sgreen);
            sgreen.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.ColorDialog.2
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    ColorDialog.this.green = progress;
                    gtext.setText(Integer.toString(progress));
                    ctext.setBackgroundDrawable(ColorDialog.this.getColor(Color.argb(255, ColorDialog.this.red, ColorDialog.this.green, ColorDialog.this.blue), dps05));
                }
            });
            final TextView btext = new TextView(ba.context);
            btext.setLayoutParams(tparams);
            btext.setGravity(3);
            btext.setText(Integer.toString(this.blue));
            linearLayout.addView(btext);
            SeekBar sblue = new SeekBar(ba.context);
            sblue.setMax(255);
            sblue.setProgress(this.blue);
            sblue.setBackgroundDrawable(getColor(Colors.Blue, dps05));
            sblue.setLayoutParams(rparams);
            sblue.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.ColorDialog.3
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    ColorDialog.this.blue = progress;
                    btext.setText(Integer.toString(progress));
                    ctext.setBackgroundDrawable(ColorDialog.this.getColor(Color.argb(255, ColorDialog.this.red, ColorDialog.this.green, ColorDialog.this.blue), dps05));
                }
            });
            linearLayout.addView(sblue);
            alertDialogCreate.setView(linearLayout);
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            alertDialogCreate.setTitle(title);
            if (Positive.length() > 0) {
                alertDialogCreate.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                alertDialogCreate.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                alertDialogCreate.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                Drawable bd = new BitmapDrawable(icon);
                alertDialogCreate.setIcon(bd);
            }
            Msgbox.msgbox(alertDialogCreate, false);
            this.red = sred.getProgress();
            this.green = sgreen.getProgress();
            this.blue = sblue.getProgress();
            this.response = dr.res;
            return dr.res;
        }

        public int getRed() {
            return this.red;
        }

        public void setRed(int red) {
            this.red = red;
        }

        public int getGreen() {
            return this.green;
        }

        public void setGreen(int green) {
            this.green = green;
        }

        public int getBlue() {
            return this.blue;
        }

        public void setBlue(int blue) {
            this.blue = blue;
        }

        public int getRGB() {
            return Color.rgb(this.red, this.green, this.blue);
        }

        public void setRGB(int color) {
            this.red = Color.red(color);
            this.green = Color.green(color);
            this.blue = Color.blue(color);
        }

        public int ARGB(int alpha) {
            return Color.argb(alpha, this.red, this.green, this.blue);
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public int getResponse() {
            return this.response;
        }
    }

    @BA.ActivityObject
    @BA.ShortName("ColorDialogHSV")
    public static class ColorDialogHSV {
        private float[] hsv = new float[3];
        private int response;

        /* JADX INFO: Access modifiers changed from: private */
        public GradientDrawable getColor(int color, float radius) {
            GradientDrawable gd = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{color, color});
            gd.setCornerRadius(radius);
            return gd;
        }

        private GradientDrawable getGradient(int[] colors, float radius) {
            GradientDrawable gd = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, colors);
            gd.setCornerRadius(radius);
            return gd;
        }

        public int Show(String title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(ba.context).create();
            float diptopx = ba.context.getResources().getDisplayMetrics().density;
            int dps20 = (int) (20.0f * diptopx);
            int dps10 = (int) (10.0f * diptopx);
            final int dps05 = (int) (5.0f * diptopx);
            LinearLayout linearLayout = new LinearLayout(ba.context);
            LinearLayout.LayoutParams lparams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setLayoutParams(lparams);
            linearLayout.setOrientation(1);
            final TextView ctext = new TextView(ba.context);
            LinearLayout.LayoutParams cparams = new LinearLayout.LayoutParams(-1, -1);
            cparams.setMargins(dps20, dps10, dps20, dps20);
            cparams.height = dps20 * 2;
            ctext.setLayoutParams(cparams);
            ctext.setBackgroundDrawable(getColor(Color.HSVToColor(this.hsv), dps05));
            linearLayout.addView(ctext);
            final TextView rtext = new TextView(ba.context);
            LinearLayout.LayoutParams tparams = new LinearLayout.LayoutParams(-2, -2);
            tparams.setMargins(dps20, 0, dps20, 0);
            rtext.setLayoutParams(tparams);
            rtext.setGravity(3);
            rtext.setText("Hue = " + Float.toString(this.hsv[0]));
            linearLayout.addView(rtext);
            SeekBar sred = new SeekBar(ba.context);
            sred.setMax(3600);
            sred.setProgress((int) (this.hsv[0] * 10.0f));
            sred.setBackgroundDrawable(getGradient(new int[]{-65536, Colors.Green, Colors.Blue, -65536}, dps05));
            LinearLayout.LayoutParams rparams = new LinearLayout.LayoutParams(-1, -2);
            rparams.setMargins(dps10, dps10, dps10, dps10);
            sred.setLayoutParams(rparams);
            linearLayout.addView(sred);
            sred.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.ColorDialogHSV.1
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    ColorDialogHSV.this.hsv[0] = progress / 10.0f;
                    rtext.setText("Hue = " + Float.toString(ColorDialogHSV.this.hsv[0]));
                    ctext.setBackgroundDrawable(ColorDialogHSV.this.getColor(Color.HSVToColor(ColorDialogHSV.this.hsv), dps05));
                }
            });
            final TextView gtext = new TextView(ba.context);
            gtext.setLayoutParams(tparams);
            gtext.setGravity(3);
            gtext.setText("Saturation = " + Float.toString(this.hsv[1]));
            linearLayout.addView(gtext);
            SeekBar sgreen = new SeekBar(ba.context);
            sgreen.setMax(1000);
            sgreen.setProgress((int) (this.hsv[1] * 1000.0f));
            sgreen.setBackgroundDrawable(getGradient(new int[]{Colors.DarkGray, -1}, dps05));
            sgreen.setLayoutParams(rparams);
            linearLayout.addView(sgreen);
            sgreen.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.ColorDialogHSV.2
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    ColorDialogHSV.this.hsv[1] = progress / 1000.0f;
                    gtext.setText("Saturation = " + Float.toString(ColorDialogHSV.this.hsv[1]));
                    ctext.setBackgroundDrawable(ColorDialogHSV.this.getColor(Color.HSVToColor(ColorDialogHSV.this.hsv), dps05));
                }
            });
            final TextView btext = new TextView(ba.context);
            btext.setLayoutParams(tparams);
            btext.setGravity(3);
            btext.setText("Value = " + Float.toString(this.hsv[2]));
            linearLayout.addView(btext);
            SeekBar sblue = new SeekBar(ba.context);
            sblue.setMax(1000);
            sblue.setProgress((int) (this.hsv[2] * 1000.0f));
            sblue.setBackgroundDrawable(getGradient(new int[]{Colors.DarkGray, -1}, dps05));
            sblue.setLayoutParams(rparams);
            sblue.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.ColorDialogHSV.3
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    ColorDialogHSV.this.hsv[2] = progress / 1000.0f;
                    btext.setText("Value = " + Float.toString(ColorDialogHSV.this.hsv[2]));
                    ctext.setBackgroundDrawable(ColorDialogHSV.this.getColor(Color.HSVToColor(ColorDialogHSV.this.hsv), dps05));
                }
            });
            linearLayout.addView(sblue);
            alertDialogCreate.setView(linearLayout);
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            alertDialogCreate.setTitle(title);
            if (Positive.length() > 0) {
                alertDialogCreate.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                alertDialogCreate.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                alertDialogCreate.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                Drawable bd = new BitmapDrawable(icon);
                alertDialogCreate.setIcon(bd);
            }
            Msgbox.msgbox(alertDialogCreate, false);
            this.response = dr.res;
            return dr.res;
        }

        public float getHue() {
            return this.hsv[0];
        }

        public void setHue(float hue) {
            this.hsv[0] = hue;
        }

        public float getSaturation() {
            return this.hsv[1];
        }

        public void setSaturation(float saturation) {
            this.hsv[1] = saturation;
        }

        public float getValue() {
            return this.hsv[2];
        }

        public void setValue(float value) {
            this.hsv[2] = value;
        }

        public int getRGB() {
            return Color.HSVToColor(this.hsv);
        }

        public void setRGB(int color) {
            Color.colorToHSV(color, this.hsv);
        }

        public int ARGB(int alpha) {
            return Color.HSVToColor(alpha, this.hsv);
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public int getResponse() {
            return this.response;
        }
    }

    @BA.ActivityObject
    @BA.ShortName("ColorPickerDialog")
    public static class ColorPickerDialog {
        private int chosen;
        private int response;
        int orange = Colors.RGB(255, 140, 0);
        int green = Colors.RGB(0, 128, 0);
        int springgreen = Colors.RGB(0, 255, TransportMediator.KEYCODE_MEDIA_PAUSE);
        int maroon = Colors.RGB(128, 0, 0);
        int navy = Colors.RGB(0, 0, 128);
        int royalblue = Colors.RGB(65, 105, FTPReply.DATA_CONNECTION_OPEN);
        private int[] stdpalette = {-65536, Colors.Magenta, this.orange, this.maroon, -16777216, Colors.Green, -256, this.springgreen, this.green, Colors.LightGray, Colors.Blue, Colors.Cyan, this.royalblue, this.navy, -1};
        private int[] palette = new int[this.stdpalette.length];

        public ColorPickerDialog() {
            ResetPalette();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public GradientDrawable getColor(int color, float radius) {
            GradientDrawable gd = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{color, color});
            gd.setCornerRadius(radius);
            return gd;
        }

        public int Show(String title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(ba.context).create();
            float diptopx = ba.context.getResources().getDisplayMetrics().density;
            int dps40 = (int) (40.0f * diptopx);
            int dps20 = (int) (20.0f * diptopx);
            int dps10 = (int) (10.0f * diptopx);
            final int dps05 = (int) (5.0f * diptopx);
            LinearLayout linearLayout = new LinearLayout(ba.context);
            linearLayout.setOrientation(1);
            final TextView ctext = new TextView(ba.context);
            TableRow.LayoutParams cparams = new TableRow.LayoutParams(-1, -1);
            cparams.setMargins(dps20, dps10, dps20, dps20);
            cparams.height = dps40;
            cparams.width = -1;
            ctext.setLayoutParams(cparams);
            ctext.setBackgroundDrawable(getColor(this.chosen, dps05));
            linearLayout.addView(ctext);
            TableLayout tableLayout = new TableLayout(ba.context);
            ViewGroup.LayoutParams lparams = new TableLayout.LayoutParams(-1, -2);
            tableLayout.setLayoutParams(lparams);
            tableLayout.setOrientation(1);
            tableLayout.setStretchAllColumns(true);
            for (int j = 0; j < 3; j++) {
                TableRow tableRow = new TableRow(ba.context);
                for (int i = 0; i < 5; i++) {
                    TextView btn0 = new TextView(ba.context);
                    TableRow.LayoutParams bparams = new TableRow.LayoutParams(-1, -1);
                    bparams.setMargins(dps05, dps05, dps05, 5);
                    bparams.height = dps40;
                    bparams.width = -1;
                    btn0.setLayoutParams(bparams);
                    btn0.setTag(Integer.valueOf(this.palette[(j * 5) + i]));
                    btn0.setBackgroundDrawable(getColor(this.palette[(j * 5) + i], dps05));
                    btn0.setOnClickListener(new View.OnClickListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.ColorPickerDialog.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View v) {
                            ColorPickerDialog.this.chosen = ((Integer) v.getTag()).intValue();
                            ctext.setBackgroundDrawable(ColorPickerDialog.this.getColor(ColorPickerDialog.this.chosen, dps05));
                        }
                    });
                    tableRow.addView(btn0);
                }
                tableLayout.addView(tableRow);
            }
            linearLayout.addView(tableLayout);
            alertDialogCreate.setView(linearLayout);
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            alertDialogCreate.setTitle(title);
            if (Positive.length() > 0) {
                alertDialogCreate.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                alertDialogCreate.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                alertDialogCreate.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                Drawable bd = new BitmapDrawable(icon);
                alertDialogCreate.setIcon(bd);
            }
            Msgbox.msgbox(alertDialogCreate, false);
            this.response = dr.res;
            return dr.res;
        }

        public int[] getPalette() {
            int[] newpalette = new int[this.palette.length];
            for (int i = 0; i < this.palette.length; i++) {
                newpalette[i] = this.palette[i];
            }
            return newpalette;
        }

        public void setPalette(int[] palette) {
            int numcols = Math.min(15, palette.length);
            for (int i = 0; i < numcols; i++) {
                this.palette[i] = palette[i];
            }
        }

        public void ResetPalette() {
            for (int i = 0; i < this.stdpalette.length; i++) {
                this.palette[i] = this.stdpalette[i];
            }
        }

        public int getRGB() {
            return this.chosen;
        }

        public void setRGB(int color) {
            this.chosen = (-16777216) | color;
        }

        public int GetPaletteAt(int index) {
            return this.palette[index];
        }

        public void SetPaletteAt(int index, int color) {
            this.palette[index] = (-16777216) | color;
        }

        public int ARGB(int alpha) {
            int red = (this.chosen >> 16) & 255;
            int green = (this.chosen >> 8) & 255;
            int blue = this.chosen & 255;
            return Color.argb(alpha, red, green, blue);
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public int getResponse() {
            return this.response;
        }
    }

    @BA.ActivityObject
    @BA.ShortName("NumberDialog")
    public static class NumberDialog {
        private int response;
        private int numdigits = 5;
        private final int maxdigits = 9;
        private int decimal = 0;
        private char decimalchar = '.';
        private boolean showsign = false;
        private boolean negative = false;
        private int[] numbers = new int[9];
        private TextView[] figures = new TextView[9];

        public int Show(String title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(ba.context).create();
            float diptopx = ba.context.getResources().getDisplayMetrics().density;
            int dps50 = (int) (50.0f * diptopx);
            int dps40 = (int) (40.0f * diptopx);
            int dps05 = (int) (5.0f * diptopx);
            TableLayout tableLayout = new TableLayout(ba.context);
            ViewGroup.LayoutParams lparams = new TableLayout.LayoutParams(-1, -2);
            tableLayout.setLayoutParams(lparams);
            tableLayout.setOrientation(1);
            tableLayout.setStretchAllColumns(true);
            TableRow tableRow = new TableRow(ba.context);
            for (int i = this.numdigits - 1; i >= 0; i--) {
                Button btn0 = new Button(ba.context);
                TableRow.LayoutParams bparams = new TableRow.LayoutParams(-1, -1);
                bparams.setMargins(0, 0, 0, 0);
                bparams.height = dps50;
                bparams.width = -1;
                btn0.setLayoutParams(bparams);
                btn0.setPadding(0, -dps05, 0, 0);
                btn0.setText("+");
                btn0.setTextSize(32.0f);
                btn0.setTag(Integer.valueOf(i));
                btn0.setOnClickListener(new View.OnClickListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.NumberDialog.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        int i2 = ((Integer) v.getTag()).intValue();
                        if (!NumberDialog.this.showsign || i2 != NumberDialog.this.numdigits - 1) {
                            int[] iArr = NumberDialog.this.numbers;
                            iArr[i2] = iArr[i2] + 1;
                            if (NumberDialog.this.numbers[i2] > 9) {
                                NumberDialog.this.numbers[i2] = 0;
                            }
                            NumberDialog.this.figures[i2].setText(Integer.toString(NumberDialog.this.numbers[i2]));
                            if (NumberDialog.this.decimal > 0 && NumberDialog.this.decimal == i2) {
                                NumberDialog.this.figures[i2].setText(String.valueOf(Integer.toString(NumberDialog.this.numbers[i2])) + NumberDialog.this.decimalchar);
                                return;
                            }
                            return;
                        }
                        NumberDialog.this.figures[i2].setText("+");
                    }
                });
                tableRow.addView(btn0);
            }
            tableLayout.addView(tableRow);
            TableRow row1 = new TableRow(ba.context);
            for (int i2 = this.numdigits - 1; i2 >= 0; i2--) {
                TextView btn02 = new TextView(ba.context);
                TableRow.LayoutParams bparams2 = new TableRow.LayoutParams(-1, -1);
                bparams2.setMargins(0, 0, 0, 0);
                bparams2.height = dps40;
                bparams2.width = -1;
                btn02.setLayoutParams(bparams2);
                btn02.setPadding(0, 0, 0, 0);
                btn02.setGravity(17);
                btn02.setText(Integer.toString(this.numbers[i2]));
                if (this.decimal > 0 && this.decimal == i2) {
                    btn02.setText(String.valueOf(Integer.toString(this.numbers[i2])) + this.decimalchar);
                }
                btn02.setTextSize(32.0f);
                btn02.setTag(Integer.valueOf(i2));
                row1.addView(btn02);
                this.figures[i2] = btn02;
                if (this.showsign && i2 == this.numdigits - 1) {
                    this.figures[i2].setText(this.negative ? "-" : "+");
                }
            }
            tableLayout.addView(row1);
            TableRow tableRow2 = new TableRow(ba.context);
            for (int i3 = this.numdigits - 1; i3 >= 0; i3--) {
                Button btn03 = new Button(ba.context);
                TableRow.LayoutParams bparams3 = new TableRow.LayoutParams(-1, -1);
                bparams3.setMargins(0, 0, 0, 0);
                bparams3.height = dps50;
                bparams3.width = -1;
                btn03.setLayoutParams(bparams3);
                btn03.setPadding(0, -dps05, 0, 0);
                btn03.setText("-");
                btn03.setTextSize(32.0f);
                btn03.setTag(Integer.valueOf(i3));
                btn03.setOnClickListener(new View.OnClickListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.NumberDialog.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        int i4 = ((Integer) v.getTag()).intValue();
                        if (!NumberDialog.this.showsign || i4 != NumberDialog.this.numdigits - 1) {
                            NumberDialog.this.numbers[i4] = r1[i4] - 1;
                            if (NumberDialog.this.numbers[i4] < 0) {
                                NumberDialog.this.numbers[i4] = 9;
                            }
                            NumberDialog.this.figures[i4].setText(Integer.toString(NumberDialog.this.numbers[i4]));
                            if (NumberDialog.this.decimal > 0 && NumberDialog.this.decimal == i4) {
                                NumberDialog.this.figures[i4].setText(String.valueOf(Integer.toString(NumberDialog.this.numbers[i4])) + NumberDialog.this.decimalchar);
                                return;
                            }
                            return;
                        }
                        NumberDialog.this.figures[i4].setText("-");
                    }
                });
                tableRow2.addView(btn03);
            }
            tableLayout.addView(tableRow2);
            alertDialogCreate.setView(tableLayout);
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            alertDialogCreate.setTitle(title);
            if (Positive.length() > 0) {
                alertDialogCreate.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                alertDialogCreate.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                alertDialogCreate.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                Drawable bd = new BitmapDrawable(icon);
                alertDialogCreate.setIcon(bd);
            }
            Msgbox.msgbox(alertDialogCreate, false);
            this.response = dr.res;
            return dr.res;
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public int getNumber() {
            int num = 0;
            int count = this.numdigits - 1;
            for (int i = count - (this.showsign ? 1 : 0); i >= 0; i--) {
                num = (num * 10) + this.numbers[i];
            }
            if (this.showsign && this.figures[this.numdigits - 1].getText() == "-") {
                return -num;
            }
            return num;
        }

        public void setNumber(int number) {
            this.negative = number < 0;
            int number2 = Math.abs(number);
            for (int i = 0; i < this.numdigits; i++) {
                this.numbers[i] = number2 % 10;
                number2 /= 10;
            }
        }

        public int getDigits() {
            return this.numdigits;
        }

        public void setDigits(int digits) {
            this.numdigits = Math.min(9, Math.max(digits, 1));
        }

        public int getDecimal() {
            return this.decimal;
        }

        public void setDecimal(int digits) {
            this.decimal = Math.min(8, Math.max(digits, 0));
        }

        public char getDecimalChar() {
            return this.decimalchar;
        }

        public void setDecimalChar(char decimalchar) {
            this.decimalchar = decimalchar;
        }

        public boolean getShowSign() {
            return this.showsign;
        }

        public void setShowSign(boolean show) {
            this.showsign = show;
        }

        public int getResponse() {
            return this.response;
        }
    }

    @BA.ActivityObject
    @BA.ShortName("FileDialog")
    public static class FileDialog {
        private String[] fileList;
        private int response;
        private String fileseparator = "↓ Files ↓";
        private File filepath = new File("//");
        private String chosenname = "";
        private String ftype = "";
        private String[] ftypes = this.ftype.split(",");
        private boolean fastscroll = false;
        private int scrollcol = Colors.ARGB(FTPReply.USER_LOGGED_IN, 72, 72, 72);
        private boolean onlyfolders = false;
        private boolean keyboardpopup = true;

        private class sorter implements Comparator<String> {
            private sorter() {
            }

            /* synthetic */ sorter(FileDialog fileDialog, sorter sorterVar) {
                this();
            }

            @Override // java.util.Comparator
            public int compare(String arg0, String arg1) {
                return arg0.compareToIgnoreCase(arg1);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void loadFileList(SimpleListAdapter adapter) throws RuntimeException {
            sorter sorterVar = null;
            final ArrayList<String> aldirs = new ArrayList<>();
            final ArrayList<String> alfiles = new ArrayList<>();
            adapter.items.clear();
            if (this.filepath.exists()) {
                FilenameFilter filter = new FilenameFilter() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.FileDialog.1
                    @Override // java.io.FilenameFilter
                    public boolean accept(File dir, String filename) {
                        File sel = new File(dir, filename);
                        if (sel.isDirectory()) {
                            aldirs.add(filename);
                            return true;
                        }
                        for (int i = 0; i < FileDialog.this.ftypes.length; i++) {
                            if (filename.contains(FileDialog.this.ftypes[i]) || FileDialog.this.ftype == "") {
                                alfiles.add(filename);
                                return true;
                            }
                        }
                        return false;
                    }
                };
                this.fileList = this.filepath.list(filter);
                String[] dirs = (String[]) aldirs.toArray(new String[0]);
                String[] files = (String[]) alfiles.toArray(new String[0]);
                Arrays.sort(dirs, new sorter(this, sorterVar));
                Arrays.sort(files, new sorter(this, sorterVar));
                if (this.onlyfolders) {
                    this.fileList = new String[dirs.length + 1];
                    this.fileList[0] = "..";
                    System.arraycopy(dirs, 0, this.fileList, 1, dirs.length);
                } else {
                    this.fileList = new String[dirs.length + files.length + 2];
                    this.fileList[0] = "..";
                    this.fileList[dirs.length + 1] = this.fileseparator;
                    System.arraycopy(dirs, 0, this.fileList, 1, dirs.length);
                    System.arraycopy(files, 0, this.fileList, dirs.length + 2, files.length);
                }
                for (int i = 0; i < this.fileList.length; i++) {
                    SimpleListAdapter.SingleLineData sl = new SimpleListAdapter.SingleLineData();
                    sl.Text = this.fileList[i];
                    sl.ReturnValue = null;
                    adapter.items.add(sl);
                }
                adapter.notifyDataSetChanged();
                return;
            }
            throw new RuntimeException("Path '" + this.filepath.getPath() + "'does not exist");
        }

        public int Show(String Title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) throws RuntimeException {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(ba.context).create();
            float diptopx = ba.context.getResources().getDisplayMetrics().density;
            int dps10 = (int) (10.0f * diptopx);
            LinearLayout linearLayout = new LinearLayout(ba.context);
            ViewGroup.LayoutParams lparams = new ViewGroup.LayoutParams(-1, -1);
            linearLayout.setLayoutParams(lparams);
            linearLayout.setOrientation(1);
            final EditText edit = new EditText(ba.context);
            LinearLayout.LayoutParams eparams = new LinearLayout.LayoutParams(-1, -2);
            eparams.setMargins(dps10, 0, dps10, 0);
            edit.setLayoutParams(eparams);
            edit.setGravity(7);
            edit.setHorizontallyScrolling(true);
            edit.setImeOptions(6);
            edit.setSingleLine();
            edit.setText(this.chosenname);
            linearLayout.addView(edit);
            final ListView list = new ListView(ba.context);
            list.setFastScrollEnabled(this.fastscroll);
            list.setCacheColorHint(this.scrollcol);
            final SimpleListAdapter adapter = new SimpleListAdapter(ba.context);
            list.setAdapter((ListAdapter) adapter);
            LinearLayout.LayoutParams lvparams = new LinearLayout.LayoutParams(-1, -2);
            list.setLayoutParams(lvparams);
            loadFileList(adapter);
            if (!this.keyboardpopup) {
                list.requestFocus();
            }
            list.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: anywheresoftware.b4a.agraham.dialogs.InputDialog.FileDialog.2
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    String chosenfile = (String) adapter.getItem(position);
                    chosenfile.equals("..");
                    File sel = new File(FileDialog.this.filepath, chosenfile);
                    if (!sel.isDirectory()) {
                        if (!chosenfile.equals(FileDialog.this.fileseparator)) {
                            edit.setText(chosenfile);
                            FileDialog.this.chosenname = chosenfile;
                            return;
                        }
                        return;
                    }
                    edit.setText("");
                    FileDialog.this.filepath = sel;
                    try {
                        FileDialog.this.loadFileList(adapter);
                        list.setSelection(0);
                    } catch (RuntimeException e) {
                        if (e instanceof NoSuchElementException) {
                            Common.Log(String.valueOf(e.toString()) + " " + FileDialog.this.filepath + " " + chosenfile);
                        }
                        throw e;
                    }
                }
            });
            linearLayout.addView(list);
            alertDialogCreate.setView(linearLayout);
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            alertDialogCreate.setTitle(Title);
            if (Positive.length() > 0) {
                alertDialogCreate.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                alertDialogCreate.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                alertDialogCreate.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                Drawable bd = new BitmapDrawable(icon);
                alertDialogCreate.setIcon(bd);
            }
            Msgbox.msgbox(alertDialogCreate, false);
            this.chosenname = edit.getText().toString();
            this.response = dr.res;
            return dr.res;
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public String getFileFilter() {
            return this.ftype;
        }

        public void setFileFilter(String filetype) {
            this.ftype = filetype;
            this.ftypes = this.ftype.split(",");
        }

        public String getFilePath() throws Exception {
            return this.filepath.getCanonicalPath();
        }

        public void setFilePath(String path) {
            this.filepath = new File(path, "//");
            this.chosenname = "";
        }

        public boolean getFastScroll() {
            return this.fastscroll;
        }

        public void setFastScroll(boolean fastscroll) {
            this.fastscroll = fastscroll;
        }

        public String getChosenName() {
            return this.chosenname;
        }

        public void setChosenName(String filename) {
            this.chosenname = filename;
        }

        public int getResponse() {
            return this.response;
        }

        public void setScrollingBackgroundColor(int scrollcolor) {
            this.scrollcol = scrollcolor;
        }

        public int getScrollingBackgroundColor() {
            return this.scrollcol;
        }

        public void setShowOnlyFolders(boolean onlyfolders) {
            this.onlyfolders = onlyfolders;
        }

        public boolean getShowOnlyFolders() {
            return this.onlyfolders;
        }

        public void setKeyboardPopUp(boolean keyboardpopup) {
            this.keyboardpopup = keyboardpopup;
        }

        public boolean getKeyboardPopUp() {
            return this.keyboardpopup;
        }
    }

    @BA.ActivityObject
    @BA.ShortName("CustomDialog")
    public static class CustomDialog {
        private View cview;
        private int response;

        public int Show(String Title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) throws RuntimeException {
            AlertDialog ad = new AlertDialog.Builder(ba.context).create();
            AbsoluteLayout view = new AbsoluteLayout(ba.context);
            AbsoluteLayout.LayoutParams lparams = new AbsoluteLayout.LayoutParams(0, 0, 0, 0);
            view.setLayoutParams(lparams);
            view.addView(this.cview);
            ad.setView(view);
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            ad.setTitle(Title);
            if (Positive.length() > 0) {
                ad.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                ad.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                ad.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                BitmapDrawable bd = new BitmapDrawable(icon);
                ad.setIcon(bd);
            }
            Msgbox.msgbox(ad, false);
            view.removeView(this.cview);
            this.response = dr.res;
            Msgbox.sendCloseMyLoopMessage();
            Msgbox.waitForMessage(false, true);
            InputMethodManager imm = (InputMethodManager) BA.applicationContext.getSystemService("input_method");
            imm.hideSoftInputFromWindow(ba.vg.getWindowToken(), 0);
            return dr.res;
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public void AddView(View view, int left, int top, int width, int height) {
            this.cview = view;
            AbsoluteLayout.LayoutParams cparams = new AbsoluteLayout.LayoutParams(width, height, left, top);
            this.cview.setLayoutParams(cparams);
        }

        public int getResponse() {
            return this.response;
        }
    }

    @BA.ActivityObject
    @BA.ShortName("CustomDialog2")
    public static class CustomDialog2 {
        private View cview;
        private int response;

        public int Show(String Title, String Positive, String Cancel, String Negative, BA ba, Bitmap icon) throws RuntimeException {
            AlertDialog ad = new AlertDialog.Builder(ba.context).create();
            LinearLayout view = new LinearLayout(ba.context);
            ViewGroup.LayoutParams lparams = new ViewGroup.LayoutParams(-1, -1);
            view.setGravity(17);
            view.setLayoutParams(lparams);
            view.addView(this.cview);
            ad.setView(view);
            Msgbox.DialogResponse dr = new Msgbox.DialogResponse(false);
            ad.setTitle(Title);
            if (Positive.length() > 0) {
                ad.setButton(-1, Positive, dr);
            }
            if (Negative.length() > 0) {
                ad.setButton(-2, Negative, dr);
            }
            if (Cancel.length() > 0) {
                ad.setButton(-3, Cancel, dr);
            }
            if (icon != null) {
                BitmapDrawable bd = new BitmapDrawable(icon);
                ad.setIcon(bd);
            }
            Msgbox.msgbox(ad, false);
            view.removeView(this.cview);
            this.response = dr.res;
            Msgbox.sendCloseMyLoopMessage();
            Msgbox.waitForMessage(false, true);
            InputMethodManager imm = (InputMethodManager) BA.applicationContext.getSystemService("input_method");
            imm.hideSoftInputFromWindow(ba.vg.getWindowToken(), 0);
            return dr.res;
        }

        public double getVersion() {
            return InputDialog.version;
        }

        public void AddView(View view, int width, int height) {
            this.cview = view;
            LinearLayout.LayoutParams cparams = new LinearLayout.LayoutParams(width, height);
            this.cview.setLayoutParams(cparams);
        }

        public int getResponse() {
            return this.response;
        }
    }
}

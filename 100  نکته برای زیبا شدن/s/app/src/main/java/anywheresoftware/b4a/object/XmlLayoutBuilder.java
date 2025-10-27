package anywheresoftware.b4a.object;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.objects.AnimationWrapper;
import anywheresoftware.b4a.objects.AutoCompleteEditTextWrapper;
import anywheresoftware.b4a.objects.ButtonWrapper;
import anywheresoftware.b4a.objects.CompoundButtonWrapper;
import anywheresoftware.b4a.objects.EditTextWrapper;
import anywheresoftware.b4a.objects.ImageViewWrapper;
import anywheresoftware.b4a.objects.LabelWrapper;
import anywheresoftware.b4a.objects.SeekBarWrapper;
import anywheresoftware.b4a.objects.ViewWrapper;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

@BA.Version(0.9f)
@BA.ActivityObject
@BA.ShortName("XmlLayoutBuilder")
/* loaded from: classes.dex */
public class XmlLayoutBuilder {
    private static final Class<?>[] mConstructorSignature = {Context.class, AttributeSet.class};
    private BA ba;

    public void LoadXmlLayout(BA ba, ViewGroup Parent, String LayoutFile) {
        this.ba = ba;
        if (ba.activity.getLayoutInflater().getFactory() == null) {
            ba.activity.getLayoutInflater().setFactory(new MyFactory());
        }
        ba.activity.getLayoutInflater().inflate(GetResourceId("layout", LayoutFile), Parent);
    }

    public int GetResourceId(String Type, String Name) {
        return BA.applicationContext.getResources().getIdentifier(Name, Type, BA.packageName);
    }

    public View GetView(BA ba, String Name) {
        return ba.activity.findViewById(GetResourceId("id", Name));
    }

    public Drawable GetDrawable(String Name) {
        return BA.applicationContext.getResources().getDrawable(GetResourceId("drawable", Name));
    }

    public String GetString(String Name) {
        return BA.applicationContext.getResources().getString(GetResourceId("string", Name));
    }

    public AnimationWrapper LoadAnimation(String Name, String AnimationEventName) throws IllegalAccessException, Resources.NotFoundException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AnimationWrapper aw = new AnimationWrapper();
        Animation a = AnimationUtils.loadAnimation(this.ba.context, GetResourceId("anim", Name));
        Method m = AnimationWrapper.class.getDeclaredMethod("init", BA.class, String.class, Animation.class);
        m.setAccessible(true);
        m.invoke(aw, this.ba, AnimationEventName.toLowerCase(BA.cul), a);
        return aw;
    }

    class MyFactory implements LayoutInflater.Factory {
        private final HashMap<String, Class<?>> wrappers = new HashMap<>();

        MyFactory() {
            this.wrappers.put("EditText", EditTextWrapper.class);
            this.wrappers.put("Button", ButtonWrapper.class);
            this.wrappers.put("CheckBox", CompoundButtonWrapper.CheckBoxWrapper.class);
            this.wrappers.put("RadioButton", CompoundButtonWrapper.RadioButtonWrapper.class);
            this.wrappers.put("TextView", LabelWrapper.class);
            this.wrappers.put("AutoCompleteTextView", AutoCompleteEditTextWrapper.class);
            this.wrappers.put("ToggleButton", CompoundButtonWrapper.ToggleButtonWrapper.class);
            this.wrappers.put("ImageView", ImageViewWrapper.class);
            this.wrappers.put("SeekBar", SeekBarWrapper.class);
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String tagName, Context arg1, AttributeSet attributes) {
            Class<?> cls = this.wrappers.get(tagName);
            if (cls != null) {
                String eventName = attributes.getAttributeValue("http://schemas.android.com/apk/res/android", "tag");
                if (eventName != null) {
                    try {
                        ViewWrapper vw = (ViewWrapper) cls.newInstance();
                        View v = (View) Class.forName("android.widget." + tagName).getConstructor(XmlLayoutBuilder.mConstructorSignature).newInstance(XmlLayoutBuilder.this.ba.context, attributes);
                        int id = v.getId();
                        vw.setObject(v);
                        vw.innerInitialize(XmlLayoutBuilder.this.ba, eventName.toLowerCase(BA.cul), true);
                        v.setId(id);
                        return v;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            } else if (tagName.equals("Panel")) {
                View v2 = new View(XmlLayoutBuilder.this.ba.context, attributes);
                BALayout bl = new BALayout(XmlLayoutBuilder.this.ba.context);
                bl.setLayoutParams(new BALayout.LayoutParams(v2.getLeft(), v2.getTop(), v2.getWidth(), v2.getHeight()));
                bl.setId(v2.getId());
                return bl;
            }
            return null;
        }
    }
}

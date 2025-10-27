package anywheresoftware.b4j.object;

import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@BA.Version(2.05f)
@BA.ShortName("JavaObject")
/* loaded from: classes.dex */
public class JavaObject extends AbsObjectWrapper<Object> {
    private static Field context;
    private static final FieldCache fieldCache = new FieldCache();
    private static final MethodCache methodCache = new MethodCache();
    private static final HashMap<String, Class<?>> primitives = new HashMap<>();
    private static final HashMap<Class<?>, Class<?>> primitiveToBoxed = new HashMap<>();

    static {
        primitiveToBoxed.put(Byte.TYPE, Byte.class);
        primitiveToBoxed.put(Character.TYPE, Character.class);
        primitiveToBoxed.put(Short.TYPE, Short.class);
        primitiveToBoxed.put(Integer.TYPE, Integer.class);
        primitiveToBoxed.put(Long.TYPE, Long.class);
        primitiveToBoxed.put(Float.TYPE, Float.class);
        primitiveToBoxed.put(Double.TYPE, Double.class);
        primitiveToBoxed.put(Boolean.TYPE, Boolean.class);
        primitives.put("byte", Byte.TYPE);
        primitives.put("char", Character.TYPE);
        primitives.put("short", Short.TYPE);
        primitives.put("int", Integer.TYPE);
        primitives.put("long", Long.TYPE);
        primitives.put("float", Float.TYPE);
        primitives.put("double", Double.TYPE);
        primitives.put("boolean", Boolean.TYPE);
    }

    public JavaObject InitializeContext(BA ba) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        BA aba;
        Object shared = BA.class.getDeclaredField("sharedProcessBA").get(ba);
        WeakReference<BA> activityBA = (WeakReference) shared.getClass().getDeclaredField("activityBA").get(shared);
        if (activityBA != null && (aba = activityBA.get()) != null) {
            ba = aba;
        }
        if (context == null) {
            context = BA.class.getDeclaredField("context");
        }
        setObject(context.get(ba));
        return this;
    }

    public JavaObject InitializeStatic(String ClassName) throws ClassNotFoundException {
        setObject(getCorrectClassName(ClassName));
        return this;
    }

    public JavaObject InitializeNewInstance(String ClassName, Object[] Params) throws Exception {
        Class<?> cls = getCorrectClassName(ClassName);
        if (Params == null || Params.length == 0) {
            setObject(cls.newInstance());
        } else {
            for (Constructor<?> c : cls.getConstructors()) {
                Class[] mTypes = c.getParameterTypes();
                if (arrangeAndCheckMatch(mTypes, Params)) {
                    setObject(c.newInstance(Params));
                }
            }
            throw new RuntimeException("Constructor not found.");
        }
        return this;
    }

    public JavaObject InitializeArray(String ClassName, Object[] Values) throws ClassNotFoundException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Class<?> c = primitives.get(ClassName);
        boolean primitive = c != null;
        if (!primitive) {
            c = getCorrectClassName(ClassName);
        }
        Object arr = Array.newInstance(c, Values.length);
        for (int i = 0; i < Values.length; i++) {
            Array.set(arr, i, Values[i]);
        }
        setObject(arr);
        return this;
    }

    public Object RunMethod(String MethodName, Object[] Params) throws Exception {
        Class<?> cls = getCurrentClass();
        List<Method> mm = methodCache.getMethod(cls.getName(), MethodName, Params);
        Method method = null;
        Iterator<Method> it = mm.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Method m = it.next();
            Class[] mTypes = m.getParameterTypes();
            if (arrangeAndCheckMatch(mTypes, Params)) {
                method = m;
                break;
            }
        }
        if (method == null) {
            throw new RuntimeException("Method: " + MethodName + " not matched.");
        }
        method.setAccessible(true);
        return method.invoke(getObject(), Params);
    }

    public JavaObject RunMethodJO(String MethodName, Object[] Params) throws Exception {
        return (JavaObject) AbsObjectWrapper.ConvertToWrapper(new JavaObject(), RunMethod(MethodName, Params));
    }

    private boolean arrangeAndCheckMatch(Class<?>[] clsArr, Object[] Params) {
        if (Params == null) {
            return clsArr.length == 0;
        }
        if (Params.length != clsArr.length) {
            return false;
        }
        int i = 0;
        while (i < Params.length) {
            if (Params[i] != null) {
                Class<?> p = Params[i].getClass();
                if (clsArr[i].isPrimitive()) {
                    clsArr[i] = primitiveToBoxed.get(clsArr[i]);
                }
                if (clsArr[i].isEnum() && p == String.class) {
                    Params[i] = Enum.valueOf(clsArr[i], (String) Params[i]);
                } else if (!clsArr[i].isAssignableFrom(p)) {
                    break;
                }
            }
            i++;
        }
        return i == Params.length;
    }

    public void SetField(String FieldName, Object Value) throws Exception {
        Class<?> cls = getCurrentClass();
        Field field = fieldCache.getField(cls.getName(), FieldName);
        field.set(getObject(), Value);
    }

    public Object GetField(String Field) throws Exception {
        Class<?> cls = getCurrentClass();
        Field field = fieldCache.getField(cls.getName(), Field);
        return field.get(getObject());
    }

    public JavaObject GetFieldJO(String Field) throws Exception {
        return (JavaObject) AbsObjectWrapper.ConvertToWrapper(new JavaObject(), GetField(Field));
    }

    public Object CreateEvent(BA ba, String Interface, String EventName, Object DefaultReturnValue) throws Exception {
        return createEvent(ba, Interface, EventName, false, DefaultReturnValue);
    }

    public Object CreateEventFromUI(BA ba, String Interface, String EventName, Object ReturnValue) throws Exception {
        return createEvent(ba, Interface, EventName, true, ReturnValue);
    }

    private Object createEvent(BA ba, String Interface, String EventName, boolean fromUi, Object returnValue) throws Exception {
        Object obj = getObject();
        InvocationHandler handler = new InvocationHandler(EventName, fromUi, ba, obj, returnValue) { // from class: anywheresoftware.b4j.object.JavaObject.1
            String eventName;
            Thread t = Thread.currentThread();
            private final /* synthetic */ BA val$ba;
            private final /* synthetic */ boolean val$fromUi;
            private final /* synthetic */ Object val$obj;
            private final /* synthetic */ Object val$returnValue;

            {
                this.val$fromUi = fromUi;
                this.val$ba = ba;
                this.val$obj = obj;
                this.val$returnValue = returnValue;
                this.eventName = String.valueOf(EventName.toLowerCase(BA.cul)) + "_event";
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object arg0, Method arg1, Object[] arg2) throws Throwable {
                Object[] params = {arg1.getName(), arg2};
                if (Thread.currentThread() == this.t) {
                    if (!this.val$fromUi) {
                        Object ret = this.val$ba.raiseEvent(this.val$obj, this.eventName, params);
                        if (ret == null) {
                            Object ret2 = this.val$returnValue;
                            return ret2;
                        }
                        return ret;
                    }
                    this.val$ba.raiseEventFromUI(this.val$obj, this.eventName, params);
                    Object ret3 = this.val$returnValue;
                    return ret3;
                }
                this.val$ba.raiseEventFromDifferentThread(this.val$obj, null, 0, this.eventName, false, params);
                Object ret4 = this.val$returnValue;
                return ret4;
            }
        };
        Class<?> inter = getCorrectClassName(Interface);
        return Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{inter}, handler);
    }

    private Class<?> getCurrentClass() {
        return getObject() instanceof Class ? (Class) getObject() : getObject().getClass();
    }

    private static Class<?> getCorrectClassName(String className) throws ClassNotFoundException {
        if (className.equals("Object")) {
            return Object.class;
        }
        if (className.equals("String")) {
            return String.class;
        }
        for (int i = 0; i < 3; i++) {
            try {
                Class<?> cls = Class.forName(className);
                return cls;
            } catch (ClassNotFoundException c) {
                int dot = className.lastIndexOf(".");
                if (dot == -1) {
                    if (i == 0) {
                        className = "java.lang." + className;
                    } else {
                        throw c;
                    }
                } else {
                    className = String.valueOf(className.substring(0, dot)) + "$" + className.substring(dot + 1);
                }
            }
        }
        throw new ClassNotFoundException(className);
    }

    static class FieldCache {
        private ConcurrentHashMap<String, HashMap<String, Field>> cache = new ConcurrentHashMap<>();

        FieldCache() {
        }

        public Field getField(String className, String fieldName) throws Exception {
            HashMap<String, Field> classFields = this.cache.get(className);
            if (classFields == null) {
                classFields = new HashMap<>();
                for (Field m : Class.forName(className).getFields()) {
                    classFields.put(m.getName(), m);
                }
                this.cache.put(className, classFields);
            }
            Field m2 = classFields.get(fieldName);
            if (m2 == null) {
                throw new RuntimeException("Field: " + fieldName + " not found in: " + className);
            }
            return m2;
        }
    }

    static class MethodCache {
        private static final HashMap<String, ArrayList<Method>> cantGetAllMethods = new HashMap<>();
        private ConcurrentHashMap<String, HashMap<String, ArrayList<Method>>> cache = new ConcurrentHashMap<>();

        MethodCache() {
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.util.List<java.lang.reflect.Method> getMethod(java.lang.String r18, java.lang.String r19, java.lang.Object[] r20) throws java.lang.Exception {
            /*
                Method dump skipped, instructions count: 255
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: anywheresoftware.b4j.object.JavaObject.MethodCache.getMethod(java.lang.String, java.lang.String, java.lang.Object[]):java.util.List");
        }
    }
}

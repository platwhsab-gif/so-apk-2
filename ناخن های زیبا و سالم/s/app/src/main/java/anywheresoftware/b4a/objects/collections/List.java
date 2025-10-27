package anywheresoftware.b4a.objects.collections;

import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

@BA.ShortName("List")
/* loaded from: classes.dex */
public class List extends AbsObjectWrapper<java.util.List<Object>> implements BA.IterableList {
    public void Initialize() {
        setObject(new ArrayList());
    }

    public void Initialize2(List Array) {
        setObject(Array.getObject());
    }

    public void Clear() {
        getObject().clear();
    }

    public void Add(Object item) {
        Object prev;
        if (BA.debugMode && getObject().size() > 0 && (prev = Get(getSize() - 1)) != null && prev == item && !(prev instanceof String) && !(prev instanceof Number) && !(prev instanceof Boolean)) {
            BA.WarningEngine.warn(BA.WarningEngine.SAME_OBJECT_ADDED_TO_LIST);
        }
        getObject().add(item);
    }

    public void AddAll(List List) {
        getObject().addAll(List.getObject());
    }

    public void AddAllAt(int Index, List List) {
        getObject().addAll(Index, List.getObject());
    }

    public void RemoveAt(int Index) {
        getObject().remove(Index);
    }

    public void InsertAt(int Index, Object Item) {
        getObject().add(Index, Item);
    }

    @Override // anywheresoftware.b4a.BA.IterableList
    public Object Get(int Index) {
        return getObject().get(Index);
    }

    public void Set(int Index, Object Item) {
        getObject().set(Index, Item);
    }

    @Override // anywheresoftware.b4a.BA.IterableList
    public int getSize() {
        return getObject().size();
    }

    public int IndexOf(Object Item) {
        return getObject().indexOf(Item);
    }

    public void Sort(boolean Ascending) {
        if (Ascending) {
            Collections.sort(getObject());
        } else {
            Collections.sort(getObject(), new Comparator<Comparable>() { // from class: anywheresoftware.b4a.objects.collections.List.1
                @Override // java.util.Comparator
                public int compare(Comparable o1, Comparable o2) {
                    return o2.compareTo(o1);
                }
            });
        }
    }

    public void SortType(String FieldName, boolean Ascending) throws NoSuchFieldException, SecurityException {
        sortList(FieldName, Ascending, false);
    }

    public void SortTypeCaseInsensitive(String FieldName, boolean Ascending) throws NoSuchFieldException, SecurityException {
        sortList(FieldName, Ascending, true);
    }

    private void sortList(String FieldName, final boolean Ascending, final boolean caseInsensitive) throws NoSuchFieldException, SecurityException {
        if (getSize() != 0) {
            Object o1 = Get(0);
            final Field f = o1.getClass().getDeclaredField(FieldName);
            f.setAccessible(true);
            Comparator<Object> c = new Comparator<Object>() { // from class: anywheresoftware.b4a.objects.collections.List.2
                @Override // java.util.Comparator
                public int compare(Object o12, Object o2) {
                    int cmp;
                    try {
                        if (caseInsensitive) {
                            cmp = String.valueOf(f.get(o12)).compareToIgnoreCase(String.valueOf(f.get(o2)));
                        } else {
                            cmp = ((Comparable) f.get(o12)).compareTo(f.get(o2));
                        }
                        return (Ascending ? 1 : -1) * cmp;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            };
            Collections.sort(getObject(), c);
        }
    }

    public void SortCaseInsensitive(boolean Ascending) {
        if (Ascending) {
            Collections.sort(getObject(), new Comparator<Comparable>() { // from class: anywheresoftware.b4a.objects.collections.List.3
                @Override // java.util.Comparator
                public int compare(Comparable o1, Comparable o2) {
                    return o1.toString().compareToIgnoreCase(o2.toString());
                }
            });
        } else {
            Collections.sort(getObject(), new Comparator<Comparable>() { // from class: anywheresoftware.b4a.objects.collections.List.4
                @Override // java.util.Comparator
                public int compare(Comparable o1, Comparable o2) {
                    return o2.toString().compareToIgnoreCase(o1.toString());
                }
            });
        }
    }
}

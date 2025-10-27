package com.thoughtbot.expandablerecyclerview.models;

import android.util.SparseBooleanArray;
import java.util.List;

/* loaded from: classes.dex */
public class ExpandableList {
    public SparseBooleanArray expandedGroupIndexes = new SparseBooleanArray();
    public List<? extends ExpandableGroup> groups;

    public ExpandableList(List<? extends ExpandableGroup> list) {
        this.groups = list;
        for (int i = 0; i < list.size(); i++) {
            this.expandedGroupIndexes.put(i, false);
        }
    }

    private int numberOfVisibleItemsInGroup(int i) {
        if (this.expandedGroupIndexes.get(i)) {
            return this.groups.get(i).getItemCount() + 1;
        }
        return 1;
    }

    public int getVisibleItemCount() {
        int iNumberOfVisibleItemsInGroup = 0;
        for (int i = 0; i < this.groups.size(); i++) {
            iNumberOfVisibleItemsInGroup += numberOfVisibleItemsInGroup(i);
        }
        return iNumberOfVisibleItemsInGroup;
    }

    public ExpandableListPosition getUnflattenedPosition(int i) {
        int i2 = i;
        for (int i3 = 0; i3 < this.groups.size(); i3++) {
            int iNumberOfVisibleItemsInGroup = numberOfVisibleItemsInGroup(i3);
            if (i2 == 0) {
                return ExpandableListPosition.obtain(2, i3, -1, i);
            }
            if (i2 < iNumberOfVisibleItemsInGroup) {
                return ExpandableListPosition.obtain(1, i3, i2 - 1, i);
            }
            i2 -= iNumberOfVisibleItemsInGroup;
        }
        throw new RuntimeException("Unknown state");
    }

    public int getFlattenedGroupIndex(ExpandableListPosition expandableListPosition) {
        int i = expandableListPosition.groupPos;
        int iNumberOfVisibleItemsInGroup = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iNumberOfVisibleItemsInGroup += numberOfVisibleItemsInGroup(i2);
        }
        return iNumberOfVisibleItemsInGroup;
    }

    public int getFlattenedChildIndex(long j) {
        return getFlattenedChildIndex(ExpandableListPosition.obtainPosition(j));
    }

    public int getFlattenedChildIndex(ExpandableListPosition expandableListPosition) {
        int i = expandableListPosition.groupPos;
        int i2 = expandableListPosition.childPos;
        int iNumberOfVisibleItemsInGroup = 0;
        for (int i3 = 0; i3 < i; i3++) {
            iNumberOfVisibleItemsInGroup += numberOfVisibleItemsInGroup(i3);
        }
        return iNumberOfVisibleItemsInGroup + i2 + 1;
    }

    public int getFlattenedFirstChildIndex(ExpandableListPosition expandableListPosition) {
        return getFlattenedGroupIndex(expandableListPosition) + 1;
    }

    public int getExpandableGroupItemCount(ExpandableListPosition expandableListPosition) {
        return this.groups.get(expandableListPosition.groupPos).getItemCount();
    }

    public ExpandableGroup getExpandableGroup(ExpandableListPosition expandableListPosition) {
        return this.groups.get(expandableListPosition.groupPos);
    }
}

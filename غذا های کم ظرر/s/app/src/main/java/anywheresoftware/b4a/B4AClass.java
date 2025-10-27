package anywheresoftware.b4a;

/* loaded from: classes.dex */
public interface B4AClass {
    boolean IsInitialized();

    BA getActivityBA();

    BA getBA();

    public static abstract class ImplB4AClass implements B4AClass {
        public BA ba;
        protected ImplB4AClass mostCurrent;

        @Override // anywheresoftware.b4a.B4AClass
        public BA getBA() {
            return this.ba;
        }

        @Override // anywheresoftware.b4a.B4AClass
        public BA getActivityBA() {
            BA aba = null;
            if (this.ba.sharedProcessBA.activityBA != null) {
                BA aba2 = this.ba.sharedProcessBA.activityBA.get();
                aba = aba2;
            }
            if (aba == null) {
                BA aba3 = this.ba;
                return aba3;
            }
            return aba;
        }

        public String toString() {
            return BA.TypeToString(this, true);
        }

        @Override // anywheresoftware.b4a.B4AClass
        public boolean IsInitialized() {
            return this.ba != null;
        }
    }
}

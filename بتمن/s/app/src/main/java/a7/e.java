package a7;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    public static <T> void a(Appendable appendable, T t8, u6.l<? super T, ? extends CharSequence> lVar) {
        CharSequence charSequenceValueOf;
        kotlin.jvm.internal.i.e(appendable, "<this>");
        if (lVar == null) {
            if (!(t8 == 0 ? true : t8 instanceof CharSequence)) {
                if (t8 instanceof Character) {
                    appendable.append(((Character) t8).charValue());
                    return;
                }
                charSequenceValueOf = String.valueOf((Object) t8);
            }
            appendable.append(charSequenceValueOf);
        }
        t8 = (T) lVar.invoke(t8);
        charSequenceValueOf = (CharSequence) t8;
        appendable.append(charSequenceValueOf);
    }
}

package com.google.android.gms.tasks;

/* loaded from: classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(Task<?> task) {
        if (!task.m()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excI = task.i();
        String strConcat = excI != null ? "failure" : task.n() ? "result ".concat(String.valueOf(task.j())) : task.l() ? "cancellation" : "unknown issue";
        return new DuplicateTaskCompletionException(strConcat.length() != 0 ? "Complete with: ".concat(strConcat) : new String("Complete with: "), excI);
    }
}

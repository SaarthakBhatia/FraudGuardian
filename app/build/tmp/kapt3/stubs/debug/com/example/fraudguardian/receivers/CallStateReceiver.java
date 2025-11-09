package com.example.fraudguardian.receivers;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/example/fraudguardian/receivers/CallStateReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "isNumberInContacts", "", "context", "Landroid/content/Context;", "phoneNumber", "", "onReceive", "", "intent", "Landroid/content/Intent;", "recordCallEvent", "number", "status", "app_debug"})
public final class CallStateReceiver extends android.content.BroadcastReceiver {
    
    public CallStateReceiver() {
        super();
    }
    
    @java.lang.Override()
    public void onReceive(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
    }
    
    /**
     * Log every incoming ring into Room for call history
     */
    private final void recordCallEvent(android.content.Context context, java.lang.String number, java.lang.String status) {
    }
    
    /**
     * Efficient contact lookup
     */
    private final boolean isNumberInContacts(android.content.Context context, java.lang.String phoneNumber) {
        return false;
    }
}
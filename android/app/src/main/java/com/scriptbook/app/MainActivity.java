package com.scriptbook.app;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(android.os.Bundle savedInstanceState) {
        registerPlugin(ScriptBookDownloadsPlugin.class);
        super.onCreate(savedInstanceState);
    }
}

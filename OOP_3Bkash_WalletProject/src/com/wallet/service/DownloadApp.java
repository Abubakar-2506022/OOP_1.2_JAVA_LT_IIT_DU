package com.wallet.service;

import com.wallet.model.*;

public class DownloadApp extends Service {
    public DownloadApp() { super("8", "Download App"); }

    @Override
    public void run(PersonalAccount user, WalletStore store, Input input) {
        System.out.println(" An SMS with the app link would go to : " + user.getNumber()+"\n Click the link and download the app.");
    }
}

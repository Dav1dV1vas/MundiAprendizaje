package ec.edu.espoch.mundiaprendizaje.controller;

import ec.edu.espoch.mundiaprendizaje.service.AuthService;
import ec.edu.espoch.mundiaprendizaje.util.ValidationUtil;
import ec.edu.espoch.mundiaprendizaje.view.LoginView;

public final class LoginController {
    private final NavigationController nav;
    private final LoginView view;
    private final AuthService authService;

    public LoginController(NavigationController nav, LoginView view, AuthService authService) {
        this.nav = nav;
        this.view = view;
        this.authService = authService;
    }

    public void wire() {
        view.loginBtn().setDefaultButton(true);

        view.helpBtn().setOnAction(e -> nav.showHelp());

        view.loginBtn().setOnAction(e -> {
            String u = view.usernameField().getText();
            String p = view.passwordField().getText();

            String errU = ValidationUtil.validateUsername(u);
            if (errU != null) { view.messageLabel().setText(errU); return; }
            String errP = ValidationUtil.validatePassword(p);
            if (errP != null) { view.messageLabel().setText(errP); return; }

            AuthService.LoginResult res = authService.loginOrRegister(u.trim(), p);
            view.messageLabel().setText(res.message());

            if (res.ok()) {
                nav.setCurrentUser(res.user());
                nav.showDashboard();
            }
        });
    }
}

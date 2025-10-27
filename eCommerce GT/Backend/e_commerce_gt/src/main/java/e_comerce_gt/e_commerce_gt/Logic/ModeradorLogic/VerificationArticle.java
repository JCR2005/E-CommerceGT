package e_comerce_gt.e_commerce_gt.Logic.ModeradorLogic;

import java.sql.Date;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import e_comerce_gt.e_commerce_gt.model.Article;
import e_comerce_gt.e_commerce_gt.model.Estatus;
import e_comerce_gt.e_commerce_gt.model.HistorialNotificaciones;
import e_comerce_gt.e_commerce_gt.model.User;
import e_comerce_gt.e_commerce_gt.repository.ArticleRepository;
import e_comerce_gt.e_commerce_gt.repository.HistoryNotificationRepository;
import e_comerce_gt.e_commerce_gt.repository.UserRepository;
import e_comerce_gt.e_commerce_gt.service.EmailService;

@Service
public class VerificationArticle {

    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HistoryNotificationRepository historyNotificationRepository;

    private final EmailService emailService;

    public VerificationArticle(EmailService emailService) {
        this.emailService = emailService;
    }

    public void verifyArticle(int idArticle, boolean isApproved) {
        System.out.println("ID del artículo a verificar: " + idArticle);
        System.out.println("¿Aprobado?: " + isApproved);
        Article article = articleRepository.findById(idArticle);
        User user = userRepository.findById(article.getIdCliente());

        String to = user.getCorreo();
        String subject = isApproved ? "Articulo aprobado( " + article.getNombre() + " )" : "Articulo rechazado( " + article.getNombre() + " )";
        String body;

        String tipoNotificacion = isApproved ? "exito" : "advertencia";
        if (isApproved) {
            article.setEstatus(Estatus.aprobado);
            body = mandarEmailAprobado(user, to, subject);
        } else {
            article.setEstatus(Estatus.rechazado);
            body = mandarEmailRechazado(user, to, subject);
        }

        addNotificationToHistory(user.getId(), tipoNotificacion, body);
        articleRepository.save(article);
    }

    private void addNotificationToHistory(int idCliente, String subject, String body) {
        HistorialNotificaciones historial = new HistorialNotificaciones(idCliente, subject, body, Date.valueOf(LocalDateTime.now().toLocalDate()));
        historyNotificationRepository.save(historial);
    }

    public String mandarEmailAprobado(User user, String to, String subject) {
        String body = """
                      
                      \u00a1Felicidades! """ + user.getNombre() + " \n"
                + "\n"
                + "Tu articulo ha sido aprobado. \n"
                + "\n"
                + " Revisa tu panel de usuario para más detalles. \n"
                + "\n"
                + "Tu articulo ha pasado con éxito nuestro proceso de revisión y ahora está disponible para la venta en nuestra plataforma. \n"
                + "\n"
                + "Gracias por contribuir a nuestra comunidad con productos de calidad. \n"
                + "Estamos emocionados de ver cómo tu articulo puede beneficiar a otros usuarios. \n"
                + "\n"
                + "Recuerda que puedes gestionar tu articulo y realizar actualizaciones desde tu panel de usuario. \n"
                + "\n"
                + "¡Gracias por ser parte de nuestra comunidad! \n"
                + "\n"
                + "Esperamos que esta sea la primera de muchas ventas exitosas. \n"
                + "\n"
                + "¡Buena suerte con tus ventas! \n"
                + "\n"
                + "Si tienes alguna pregunta, no dudes en contactarnos. \n"
                + "\n"
                + "ATT. Equipo de eCommerce GT";
        sendEmail(to, subject, body);
        return body;
    }

    private String mandarEmailRechazado(User user, String to, String subject) {
        String body = """
                      
                      \u00a1Malas noticias! """ + user.getNombre() + " \n"
                + "\n"
                + "Tu articulo ha sido rechazado. \n"
                + "\n"
                + " Revisa tu panel de usuario para más detalles. \n"
                + "\n"
                + "Se encontraron problemas con tu articulo. \n"
                + "Por favor, corrige los problemas y vuelve a enviarlo para su revisión. \n"
                + "\n"
                + "Recuerda que la calidad y la conformidad son esenciales para mantener un mercado seguro y confiable. \n"
                + "\n"
                + "¡No te desanimes! Estamos aquí para ayudarte a mejorar y tener éxito. \n"
                + "\n"
                + "Trabajemos juntos para que tu articulo cumpla con nuestros estándares. \n"
                + "\n"
                + "¡Gracias por ser parte de nuestra comunidad! \n"
                + "\n"
                + "Esperamos ver tu articulo mejorado pronto. \n"
                + "\n"
                + "Recuerda que cada intento es una oportunidad para aprender y crecer. \n"
                + "\n"
                + "¡Ánimo y sigue adelante! \n"
                + "\n"
                + "Estamos aquí para apoyarte en cada paso del camino. \n"
                + "\n"
                + "¡Tú puedes lograrlo! \n"
                + "\n"
                + "Si tienes alguna pregunta, no dudes en contactarnos. \n"
                + "\n"
                + "ATT. Equipo de eCommerce GT";
        sendEmail(to, subject, body);

        return body;
    }

    public void sendEmail(String to, String subject, String body) {
        emailService.sendSimpleEmail(to, subject, body);
    }

}

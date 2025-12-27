package ru.itis.shop.config;

import com.zaxxer.hikari.HikariDataSource;
import freemarker.template.Configuration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.itis.shop.accounts.service.AccountsService;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class ServletListener implements ServletContextListener {

    private HikariDataSource dataSource;

    @Override
    public void contextInitialized(ServletContextEvent servletContextEvent) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        AccountsService accountsService = context.getBean(AccountsService.class);
        Configuration configuration = context.getBean(Configuration.class);
        servletContextEvent.getServletContext().setAttribute("accountService", accountsService);
        servletContextEvent.getServletContext().setAttribute("freemarkerConfiguration", configuration);

        dataSource = (HikariDataSource) context.getBean("dataSource");
    }

    @Override
    public void contextDestroyed(ServletContextEvent servletContextEvent) {
        if (dataSource != null) dataSource.close();
    }
}
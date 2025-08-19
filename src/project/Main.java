package project;

import project.bin.User;
import project.repository.*;
import project.service.*;
import project.view.View;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        RepositoryUser repositoryUser = new RepositoryUserJob();
        RepositoryFilm repositoryFilm = new RepositoryFilmJob();
        RepositoryTicket repositoryTicket = new RepositoryTicketJob();
        RepositoryTimeTable repositoryTimeTable = new RepositoryTimeTableJob();
        ServiceUser serviceUser = new ServiceUser(repositoryUser);
        ServiceFilm serviceFilm = new ServiceFilm(repositoryFilm);
        ServiceTicket serviceTicket = new ServiceTicket(repositoryTicket);
        ServiceTimeTable serviceTimeTable = new ServiceTimeTable(repositoryTimeTable);
        Service service = new Service(serviceFilm, serviceTicket, serviceUser,serviceTimeTable);
        View view = new View(service);
        view.start();


    }
}
package project.view;

import project.parser.DateTimeParser;
import project.bin.Film;
import project.bin.Ticket;
import project.bin.TimeTable;
import project.bin.User;
import project.service.Service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class View {
    Service service;

    public View(Service service) {
        this.service = service;
    }

    public void start() throws SQLException, ClassNotFoundException {
        Scanner scanner = new Scanner(System.in);
        int input;
        while (true) {
            System.out.println("===Welcome to cinema Space ground===");
            System.out.println("1. Login to account \n" +
                    "2. Registration \n" +
                    "3. Exit");
            input = scanner.nextInt();
            System.out.println();
            switch (input) {
                case 1: {
                    System.out.print("Enter your login->  ");
                    String login;
                    login = scanner.next();
                    System.out.print("Enter your password->  ");
                    String password;
                    password = scanner.next();
                    User user = service.readUser(login, password);
                    if (user != null) {
                        switch (user.getUserLvl()) {
                            case 1: {
                                System.out.println("1. View TimeTable \n" +
                                        "2. Buy ticket \n" +
                                        "3. Return ticket \n" +
                                        "4. My ticket \n" +
                                        "5. Update account \n" +
                                        "6. Exit");
                                input = scanner.nextInt();
                                switch (input) {
                                    case 1: {
                                        service.readAllTimeTable();
                                    }
                                    case 2: {
                                        System.out.print("Please inter number film in Timetable-> ");
                                        int id = scanner.nextInt();
                                        List<Ticket> tickets = service.readAllTicketTimeTable(id);
                                        System.out.println(tickets);
                                        System.out.print("Please enter number of ticket-> ");
                                        id = scanner.nextInt();
                                        for (int i = 0; i < tickets.size(); i++) {
                                            if (tickets.get(i).getId() == id) {
                                                Ticket ticket = tickets.get(i);
                                                ticket.setIdUser(user.getId());
                                            }
                                        }


                                    }
                                    case 3: {
                                        List<Ticket> tickets = service.readAllTicketUser(user.getId());
                                        System.out.print("Enter number ticket-> ");
                                        input = scanner.nextInt();
                                        Ticket ticket;
                                        for (int i = 0; i < tickets.size(); i++) {
                                            if (tickets.get(i).getId() == input) {
                                                ticket = tickets.get(i);
                                                ticket.setIdUser(-1);
                                                service.updateTicket(ticket, ticket.getId());
                                            }
                                        }


                                    }
                                    case 4: {
                                        System.out.println(service.readAllTicketUser(user.getId()));

                                    }
                                    case 5: {
                                        System.out.println("1. Update login \n" +
                                                "2. Update password \n" +
                                                "3. Exit");
                                        System.out.print("Enter your action-> ");
                                        input = scanner.nextInt();
                                        switch (input) {
                                            case 1: {
                                                System.out.print("Enter new login-> ");
                                                String newLogin = scanner.next();
                                                if (!service.searchUser(newLogin)) {
                                                    user.setLogin(newLogin);
                                                    service.updateUser(user, user.getId());
                                                } else {
                                                    System.out.println("This login is unavailable");
                                                }

                                            }
                                            case 2: {
                                                System.out.print("Enter new password-> ");
                                                String newPassword = scanner.next();
                                                user.setPassword(newPassword);
                                                service.updateUser(user, user.getId());
                                            }
                                            case 3:
                                                break;
                                        }
                                    }
                                }

                                //user
                            }
                            case 2:
                                System.out.println("1.Create new film \n" +
                                        "2. Update film \n" +
                                        "3. Insert film in TimeTable \n" +
                                        "4. View TimeTable \n" +
                                        "5. Update TimeTable \n" +
                                        "6. View List Films \n" +
                                        "7. Buy ticket to user\n" +
                                        "8. Return users ticket \n" +
                                        "9. Exit");
                                input = scanner.nextInt();
                                switch (input) {
                                    case 1: {
                                        System.out.print("Enter name film-> ");
                                        String name = scanner.next();
                                        Film film = new Film(name);
                                        service.createFilm(film);
                                    }
                                    case 2:{
                                        System.out.println("1. Change film name \n" +
                                                "2. Exit");
                                        input = scanner.nextInt();
                                        switch (input){
                                            case 1:{
                                                List<Film> films = service.readAllFilm();
                                                System.out.println(films);
                                                System.out.print("Enter id film to change->  ");
                                                input = scanner.nextInt();
                                                Film film = null;
                                                for (int i = 0; i < films.size(); i++) {
                                                    if (input==films.get(i).getId()){
                                                        film = films.get(i);
                                                    }
                                                }
                                                System.out.print("Enter new film name ->  ");
                                                String newName = scanner.next();
                                                film.setName(newName);
                                                service.updateFilm(film,film.getId());
                                            }
                                            case 2:{
                                                return;
                                            }
                                        }


                                    }
                                    case 3:{
                                        System.out.println(service.readAllFilm());
                                        System.out.print("Enter id film-> ");
                                        int idFilm = scanner.nextInt();
                                        System.out.print("Enter date and time film in specified format (yyyy-MM-dd HH:mm)");
                                        String dateTime = scanner.next();
                                        LocalDateTime localDateTime = DateTimeParser.getStringToDateTime(dateTime);
                                        TimeTable timeTable = new TimeTable(localDateTime,idFilm);
                                        service.createTimeTable(timeTable);
                                        System.out.print("Enter the number of tickets->  ");
                                        input = scanner.nextInt();
                                        int idTimeTable = 0;
                                        List<TimeTable> timeTables = service.readAllTimeTablesForFilm(idFilm);
                                        for (int i = 0; i < timeTables.size(); i++) {
                                            if (localDateTime==timeTables.get(i).getDateTime()){
                                                idTimeTable = timeTables.get(i).getId();
                                            }
                                        }
                                        for (int i = 1; i <= input; i++) {
                                            Ticket ticket = new Ticket(idTimeTable,i);
                                            service.createTicket(ticket);

                                        }
                                        System.out.print("1. Add more this movie \n" +
                                                "2. Exit");
                                        input = scanner.nextInt();
                                        switch (input){
                                            case 1: {
                                                System.out.print("Enter date and time film in specified format (yyyy-MM-dd HH:mm)");
                                                dateTime = scanner.next();
                                                localDateTime = DateTimeParser.getStringToDateTime(dateTime);
                                                timeTable.setDateTime(localDateTime);
                                                service.createTimeTable(timeTable);
                                                System.out.print("Enter the number of tickets->  ");
                                                input = scanner.nextInt();
                                                timeTables = service.readAllTimeTablesForFilm(idFilm);
                                                for (int i = 0; i < timeTables.size(); i++) {
                                                    if (localDateTime==timeTables.get(i).getDateTime()){
                                                        idTimeTable = timeTables.get(i).getId();
                                                    }
                                                }
                                                for (int i = 1; i <= input; i++) {
                                                    Ticket ticket = new Ticket(idTimeTable,i);
                                                    service.createTicket(ticket);

                                                }
                                            }
                                            case 2:{
                                                return;
                                            }
                                        }
                                    }

                                    case 4: {
                                        System.out.println(service.readAllTimeTable());
                                    }
                                    case 5:{
                                        System.out.println("1. Change film in TimeTable \n" +
                                                "2. Change date or time \n" +
                                                "3. Exit");
                                        input = scanner.nextInt();
                                        switch (input){
                                            case 1:{
                                                List<TimeTable> timeTables = service.readAllTimeTable();
                                                System.out.println(timeTables);
                                                System.out.print("Enter id TimeTable -> ");
                                                input = scanner.nextInt();
                                                TimeTable timeTable = null;
                                                for (int i = 0; i < timeTables.size(); i++) {
                                                    if (input == timeTables.get(i).getId()){
                                                        timeTable = timeTables.get(i);
                                                    }
                                                }
                                                List<Film> films = service.readAllFilm();
                                                System.out.println(films);
                                                System.out.print("Enter new Film id ->  ");
                                                input = scanner.nextInt();
                                                timeTable.setIdFilm(input);
                                                service.updateTimeTable(timeTable, timeTable.getId());

                                            }
                                            case 2:{
                                                List<TimeTable> timeTables = service.readAllTimeTable();
                                                System.out.println(timeTables);
                                                System.out.print("Enter id TimeTable -> ");
                                                input = scanner.nextInt();
                                                TimeTable timeTable = null;
                                                for (int i = 0; i < timeTables.size(); i++) {
                                                    if (input == timeTables.get(i).getId()){
                                                        timeTable = timeTables.get(i);
                                                    }
                                                }
                                                System.out.print("Enter date and time film in specified format (yyyy-MM-dd HH:mm)");
                                                String dateTime = scanner.next();
                                                timeTable.setDateTime(DateTimeParser.getStringToDateTime(dateTime));
                                                service.updateTimeTable(timeTable,timeTable.getId());

                                            }
                                            case 3:{
                                                break;
                                            }
                                        }
                                    }
                                    case 6: {
                                        System.out.println(service.readAllFilm());
                                    }
                                    case 7:{
                                        System.out.print("Enter id user-> ");
                                        int idUser = scanner.nextInt();
                                        System.out.print("Enter id TImeTable-> ");
                                        input = scanner.nextInt();
                                        List<Ticket> tickets = service.readAllTicketTimeTable(input);
                                        System.out.println(tickets);
                                        System.out.print("Entre id ticket-> ");
                                        input = scanner.nextInt();
                                        Ticket ticket = service.readTicket(input);
                                        ticket.setIdUser(idUser);
                                        service.updateTicket(ticket,ticket.getId());
                                    }

                                    case 8:{
                                        System.out.print("Enter id user-> ");
                                        input = scanner.nextInt();
                                        List<Ticket> tickets = service.readAllTicketUser(input);
                                        System.out.println(tickets);
                                        System.out.print("Enter id ticket-> ");
                                        Ticket ticket;
                                        for (int i = 0; i < tickets.size(); i++) {
                                            if (tickets.get(i).getId() == input) {
                                                ticket = tickets.get(i);
                                                ticket.setIdUser(-1);
                                                service.updateTicket(ticket, ticket.getId());
                                            }
                                        }
                                    }
                                    case 9:
                                        return;
                                        //manager
                                }
                            case 3:{
                                System.out.println("1. User menu \n" +
                                        "2. Film menu \n" +
                                        "3. TimeTable menu \n" +
                                        "4. Ticket menu \n" +
                                        "5. Exit");
                                input = scanner.nextInt();
                                switch (input){
                                    case 1:{
                                        System.out.println("1.Create new user \n" +
                                                "2. Update user \n" +
                                                "3. Delete user \n" +
                                                "4. Exit");
                                        input = scanner.nextInt();
                                        switch (input){
                                            case 1:{
                                                System.out.print("Please enter name and lastname-> ");
                                                String FIO = scanner.next();
                                                System.out.print("Enter login-> ");
                                                login = scanner.next();
                                                System.out.print("Enter password-> ");
                                                password = scanner.next();
                                                System.out.println("Enter user level -> ");
                                                input= scanner.nextInt();
                                                user = new User(login, password, input);
                                                service.createUser(user);
                                            }
                                            case 2:{
                                                System.out.println(service.readAllUser());
                                                System.out.print("Enter user id->  ");
                                                input = scanner.nextInt();
                                                user = service.readUser(input);
                                                System.out.println("1. Update login \n" +
                                                        "2. Update password \n" +
                                                        "3. Exit");
                                                System.out.print("Enter your action-> ");
                                                input = scanner.nextInt();
                                                switch (input) {
                                                    case 1: {
                                                        System.out.print("Enter new login-> ");
                                                        String newLogin = scanner.next();
                                                        if (!service.searchUser(newLogin)) {
                                                            user.setLogin(newLogin);
                                                            service.updateUser(user, user.getId());
                                                        } else {
                                                            System.out.println("This login is unavailable");
                                                        }

                                                    }
                                                    case 2: {
                                                        System.out.print("Enter new password-> ");
                                                        String newPassword = scanner.next();
                                                        user.setPassword(newPassword);
                                                        service.updateUser(user, user.getId());
                                                    }
                                                    case 3:
                                                        break;
                                                }
                                            }
                                            case 3:{
                                                System.out.println(service.readAllUser());
                                                System.out.print("Enter user id->  ");
                                                input = scanner.nextInt();
                                                service.deleteUser(input);

                                            }
                                            case 4:
                                                break;
                                        }
                                    }
                                    case 2:{
                                        System.out.println("1. Create new film \n" +
                                                "2. Update film \n" +
                                                "3. Delete film \n" +
                                                "4. Ext");
                                        input = scanner.nextInt();
                                        switch (input){
                                            case 1:{
                                                System.out.print("Enter name film-> ");
                                                String name = scanner.next();
                                                Film film = new Film(name);
                                                service.createFilm(film);
                                            }
                                            case 2:{
                                                System.out.println("1. Change film name \n" +
                                                        "2. Exit");
                                                input = scanner.nextInt();
                                                switch (input){
                                                    case 1:{
                                                        List<Film> films = service.readAllFilm();
                                                        System.out.println(films);
                                                        System.out.print("Enter id film to change->  ");
                                                        input = scanner.nextInt();
                                                        Film film = null;
                                                        for (int i = 0; i < films.size(); i++) {
                                                            if (input==films.get(i).getId()){
                                                                film = films.get(i);
                                                            }
                                                        }
                                                        System.out.print("Enter new film name ->  ");
                                                        String newName = scanner.next();
                                                        film.setName(newName);
                                                        service.updateFilm(film,film.getId());
                                                    }
                                                    case 2:{
                                                        return;
                                                    }
                                                }
                                            }
                                            case 3:{
                                                System.out.println(service.readAllFilm());
                                                System.out.print("Enter film id->  ");
                                                input = scanner.nextInt();
                                                service.deleteFilm(input);

                                            }
                                            case 4:
                                                break;
                                        }

                                    }
                                    case 3:{
                                        System.out.println("1. Create new TimeTable \n" +
                                                "2. Update Timetable \n" +
                                                "3. Delete Timetable \n" +
                                                "4. Exit");
                                        input = scanner.nextInt();
                                        switch (input){
                                            case 1:{
                                                System.out.println(service.readAllFilm());
                                                System.out.print("Enter id film-> ");
                                                int idFilm = scanner.nextInt();
                                                System.out.print("Enter date and time film in specified format (yyyy-MM-dd HH:mm)");
                                                String dateTime = scanner.next();
                                                LocalDateTime localDateTime = DateTimeParser.getStringToDateTime(dateTime);
                                                TimeTable timeTable = new TimeTable(localDateTime,idFilm);
                                                service.createTimeTable(timeTable);
                                                System.out.print("Enter the number of tickets->  ");
                                                input = scanner.nextInt();
                                                int idTimeTable = 0;
                                                List<TimeTable> timeTables = service.readAllTimeTablesForFilm(idFilm);
                                                for (int i = 0; i < timeTables.size(); i++) {
                                                    if (localDateTime==timeTables.get(i).getDateTime()){
                                                        idTimeTable = timeTables.get(i).getId();
                                                    }
                                                }
                                                for (int i = 1; i <= input; i++) {
                                                    Ticket ticket = new Ticket(idTimeTable,i);
                                                    service.createTicket(ticket);

                                                }
                                                System.out.print("1. Add more this movie \n" +
                                                        "2. Exit");
                                                input = scanner.nextInt();
                                                switch (input) {
                                                    case 1: {
                                                        System.out.print("Enter date and time film in specified format (yyyy-MM-dd HH:mm)");
                                                        dateTime = scanner.next();
                                                        localDateTime = DateTimeParser.getStringToDateTime(dateTime);
                                                        timeTable.setDateTime(localDateTime);
                                                        service.createTimeTable(timeTable);
                                                        System.out.print("Enter the number of tickets->  ");
                                                        input = scanner.nextInt();
                                                        timeTables = service.readAllTimeTablesForFilm(idFilm);
                                                        for (int i = 0; i < timeTables.size(); i++) {
                                                            if (localDateTime == timeTables.get(i).getDateTime()) {
                                                                idTimeTable = timeTables.get(i).getId();
                                                            }
                                                        }
                                                        for (int i = 1; i <= input; i++) {
                                                            Ticket ticket = new Ticket(idTimeTable, i);
                                                            service.createTicket(ticket);

                                                        }
                                                    }
                                                    case 2: {
                                                        return;
                                                    }
                                                }
                                            }
                                            case 2:{
                                                System.out.println("1. Change film in TimeTable \n" +
                                                        "2. Change date or time \n" +
                                                        "3. Exit");
                                                input = scanner.nextInt();
                                                switch (input){
                                                    case 1:{
                                                        List<TimeTable> timeTables = service.readAllTimeTable();
                                                        System.out.println(timeTables);
                                                        System.out.print("Enter id TimeTable -> ");
                                                        input = scanner.nextInt();
                                                        TimeTable timeTable = null;
                                                        for (int i = 0; i < timeTables.size(); i++) {
                                                            if (input == timeTables.get(i).getId()){
                                                                timeTable = timeTables.get(i);
                                                            }
                                                        }
                                                        List<Film> films = service.readAllFilm();
                                                        System.out.println(films);
                                                        System.out.print("Enter new Film id ->  ");
                                                        input = scanner.nextInt();
                                                        timeTable.setIdFilm(input);
                                                        service.updateTimeTable(timeTable, timeTable.getId());

                                                    }
                                                    case 2:{
                                                        List<TimeTable> timeTables = service.readAllTimeTable();
                                                        System.out.println(timeTables);
                                                        System.out.print("Enter id TimeTable -> ");
                                                        input = scanner.nextInt();
                                                        TimeTable timeTable = null;
                                                        for (int i = 0; i < timeTables.size(); i++) {
                                                            if (input == timeTables.get(i).getId()){
                                                                timeTable = timeTables.get(i);
                                                            }
                                                        }
                                                        System.out.print("Enter date and time film in specified format (yyyy-MM-dd HH:mm)");
                                                        String dateTime = scanner.next();
                                                        timeTable.setDateTime(DateTimeParser.getStringToDateTime(dateTime));
                                                        service.updateTimeTable(timeTable,timeTable.getId());

                                                    }
                                                    case 3:{
                                                        break;
                                                    }
                                                }
                                            }


                                            case 3:{
                                                System.out.println(service.readAllTimeTable());
                                                System.out.print("Enter timetable id->  ");
                                                input = scanner.nextInt();
                                                service.deleteTimeTable(input);

                                            }
                                            case 4:{
                                                break;
                                            }
                                        }
                                    }
                                    case  4: {
                                        System.out.println("1. Create new ticket \n" +
                                                "2. Update ticket \n" +
                                                "3. Delete ticket \n" +
                                                "4. Exit");
                                        input = scanner.nextInt();
                                        switch (input) {
                                            case 1: {
                                                System.out.println(service.readAllTimeTable());
                                                System.out.print("Enter id timetable->  ");
                                                int idTimeTable = scanner.nextInt();
                                                System.out.print("Enter number of place->  ");
                                                int numberPlace = scanner.nextInt();
                                                Ticket ticket = new Ticket(idTimeTable,numberPlace);

                                            }
                                            case 2: {
                                                System.out.println("1.Change timetable \n" +
                                                        "2. Change number of place \n" +
                                                        "3. Buy ticket to user \n" +
                                                        "4. Return users ticket \n" +
                                                        "5. Exit");
                                                List<Ticket>tickets = service.readAllTicket();
                                                input = scanner.nextInt();
                                                switch (input){
                                                    case 1:{
                                                        System.out.println(tickets);
                                                        System.out.print("Enter id ticket->  ");
                                                        int idTicket = scanner.nextInt();
                                                        System.out.println(service.readAllTimeTable());
                                                        System.out.print("Enter new id timetable->  ");
                                                        int idTimeTable = scanner.nextInt();
                                                        Ticket ticket = service.readTicket(idTicket);
                                                        ticket.setIdTimeTable(idTimeTable);
                                                        service.updateTicket(ticket,ticket.getId());
                                                    }
                                                    case 2:{
                                                        System.out.println(tickets);
                                                        System.out.print("Enter ticket id->  ");
                                                        input = scanner.nextInt();
                                                        Ticket ticket = service.readTicket(input);
                                                        System.out.print("Enter new number of place->  ");
                                                        int numberPlace = scanner.nextInt();
                                                        ticket.setPlace(numberPlace);
                                                        service.updateTicket(ticket, ticket.getId());

                                                    }
                                                    case 3:{
                                                        System.out.print("Enter id user-> ");
                                                        int idUser = scanner.nextInt();
                                                        System.out.print("Enter id TimeTable-> ");
                                                        input = scanner.nextInt();
                                                        List<Ticket> ticketsOneTimeTable = service.readAllTicketTimeTable(input);
                                                        System.out.println(ticketsOneTimeTable);
                                                        System.out.print("Enter id ticket-> ");
                                                        input = scanner.nextInt();
                                                        Ticket ticket = service.readTicket(input);
                                                        ticket.setIdUser(idUser);
                                                        service.updateTicket(ticket,ticket.getId());
                                                    }
                                                    case 4:{
                                                        System.out.print("Enter id user-> ");
                                                        input = scanner.nextInt();
                                                        List<Ticket> ticketsUser = service.readAllTicketUser(input);
                                                        System.out.println(ticketsUser);
                                                        System.out.print("Enter id ticket-> ");
                                                        Ticket ticket;
                                                        for (int i = 0; i < tickets.size(); i++) {
                                                            if (tickets.get(i).getId() == input) {
                                                                ticket = tickets.get(i);
                                                                ticket.setIdUser(-1);
                                                                service.updateTicket(ticket, ticket.getId());
                                                            }
                                                        }

                                                    }
                                                    case 5:{
                                                        break;
                                                    }
                                                }

                                            }
                                            case 3: {
                                                System.out.println(service.readAllTicket());
                                                System.out.print("Enter id ticket->  ");
                                                input = scanner.nextInt();
                                                service.deleteTicket(input);

                                            }
                                            case 4: {
                                                break;
                                            }
                                        }
                                    }
                                    case 5:{
                                        break;
                                    }
                                }

                                //admin
                            }
                        }
                        System.out.println("Hello " + user.getLogin());
                        System.out.println("1.");
                    } else {
                        System.out.println("Incorrect login or password");
                    }
                }
                case 2: {
                    System.out.print("Enter your login-> ");
                    String login = scanner.next();
                    System.out.print("Enter your password-> ");
                    String password = scanner.next();
                    User user = new User(login, password, 1);
                    service.createUser(user);
                }
            }

        }
    }
}

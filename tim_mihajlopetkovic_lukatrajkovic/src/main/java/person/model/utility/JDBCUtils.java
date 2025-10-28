package person.model.utility;

import javafx.scene.control.TableView;
import person.model.*;
import person.model.base.Server;
import person.view.MainView;
import person.view.OdabirPlanetaView;

import java.awt.desktop.PreferencesEvent;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Properties;

public class JDBCUtils {

    public static Connection connection = null;

    public static void connect() {
        Properties properties = new Properties();
        properties.put("user", "root");
        properties.put("password", "");
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/domaci", properties);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Person> selectAllFromPerson() {
        List<Person> people = new ArrayList<>();
        String query = "select * from person";
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int personId = resultSet.getInt(1);
                String firstName = resultSet.getString(2);
                String lastName = resultSet.getString(3);
                LocalDate dateOfBirth = resultSet.getDate(4).toLocalDate();
                Person person = new Person(personId, firstName, lastName, dateOfBirth);
                people.add(person);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return people;
    }

    public static void insertIntoPerson(String firstName, String lastName, LocalDate dateOfBirth) {
        String query = "insert into person (first_name, last_name, date_of_birth)" +
                "values (?, ?, str_to_date(?, '%m/%d/%Y'))";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setString(3,
                    dateOfBirth.getMonthValue() + "/" +
                    dateOfBirth.getDayOfMonth() + "/" + dateOfBirth.getYear());
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void RegistrujOsobu(String firstName, String lastName, String username, String password) {
        String query = "insert into korisnik (ime, prezime, username, password)" +
                "values (?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setString(3, username);
            statement.setString(4, password);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Integer login(String username, String password) {
        String query = "SELECT * FROM korisnik WHERE username=? AND password=?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                String username2 = resultSet.getString("username");
                String password2 = resultSet.getString("password");
                if (username.equals(username2) && password.equals(password2)) {


                    return resultSet.getInt("id_korisnika");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public static List<Planeta> getAllPlanete() {
        List<Planeta> planeteList = new ArrayList<>();
        String query = "SELECT * FROM planeta " +
                "WHERE " +
                "udaljenost_od_zvezda BETWEEN 100 AND 200 " +
                "AND najniza_temperatura BETWEEN 150 AND 250 " +
                "AND najvisa_temperatura BETWEEN 250 AND 350 " +
                "AND (najvisa_temperatura - najniza_temperatura) <= 120 " +
                "AND kiseonik BETWEEN 15 AND 25 " +
                "AND maksimalna_visina_atmosfere >= 1000 ";

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int planetaId = resultSet.getInt("planeta_id");
                int udaljenostOdZvezda = resultSet.getInt("udaljenost_od_zvezda");
                int najnizaTemperatura = resultSet.getInt("najniza_temperatura");
                int najvisaTemperatura = resultSet.getInt("najvisa_temperatura");
                int kiseonik = resultSet.getInt("kiseonik");
                int maksimalnaVisinaAtmosfere = resultSet.getInt("maksimalna_visina_atmosfere");
                int brojPreminulih = resultSet.getInt("broj_preminulih");
                String naziv = resultSet.getString("naziv");
                int gas = resultSet.getInt("gas");

                Planeta planeta = new Planeta(planetaId, udaljenostOdZvezda, najnizaTemperatura, najvisaTemperatura, kiseonik, maksimalnaVisinaAtmosfere, brojPreminulih, naziv, gas);
                planeteList.add(planeta);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return planeteList;
    }
    public static List<Stanovi> getAllStanovi(int id) {
        List<Stanovi> stanoviList = new ArrayList<>();
        String query = "SELECT * FROM stanovi WHERE planeta=?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int stanoviId = resultSet.getInt("stan_id");
                int kvadratura = resultSet.getInt("kvadratura");
                String nazivStana = resultSet.getString("naziv");
                int brojStanova = resultSet.getInt("broj_stanova");
                int planeta = resultSet.getInt("planeta");

                Stanovi stan =  new Stanovi(stanoviId, kvadratura, nazivStana, brojStanova, planeta);
                System.out.println(stanoviId + " "+ brojStanova + " "+ planeta);
                stanoviList.add(stan);

            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return stanoviList;
    }

    public static List<Prevoz> getAllPrevozi(int id) {
        List<Prevoz> prevozList = new ArrayList<>();
        String query = "SELECT * FROM prevoz WHERE planeta=?";
        try {
           PreparedStatement statement = connection.prepareStatement(query);
           statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int prevozId = resultSet.getInt("prevoz_id");
                int brojPrevoza = resultSet.getInt("broj_prevoza");
                String vrstaPrevoza = resultSet.getString("vrsta_prevoza");
                int planeta = resultSet.getInt("planeta");
                Timestamp datumVremePolaska = resultSet.getTimestamp("datum_polaska");

                Prevoz prevoz =  new Prevoz(prevozId, datumVremePolaska, vrstaPrevoza ,brojPrevoza ,planeta);
                prevozList.add(prevoz);

                System.out.println("Prevozi: "+ prevozId + " " + brojPrevoza + " " + vrstaPrevoza + " " + planeta);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return prevozList;
    }
    public static List<KupljenStan> getKupljenStanovi(int id) {
        List<KupljenStan> kupljenStanList = new ArrayList<>();

        return kupljenStanList;
    }
    public static List<KupljenStan> selectAllFromKupljeniStanovi(Integer id) {
        List<KupljenStan> kupljenStanList = new ArrayList<>();
        String query = "select * from kupljeni_stanovi where vlasnik_id=?";
        try {
           PreparedStatement statement = connection.prepareStatement(query);
           statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int kupljeniStanId = resultSet.getInt("kupljen_stan_id");
                String nazivObjekta = resultSet.getString("naziv_objekta");
                int kvadratura = resultSet.getInt("kvadratura");
                int vlasnik = resultSet.getInt("vlasnik_id");
                KupljenStan kupljenStan = new KupljenStan(kupljeniStanId, kvadratura, nazivObjekta,vlasnik);
                kupljenStanList.add(kupljenStan);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return kupljenStanList;
    }
    public static void updateStanoviBroj(int stanoviId, int newBrojStanova) {
        String query = "UPDATE stanovi SET broj_stanova = ? WHERE stan_id = ?";

        try  {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setInt(1, newBrojStanova);
            statement.setInt(2, stanoviId);
            statement.executeUpdate();
            connection.commit();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public static void insertIntoKupljenStan(int kupljenStanId, String nazivObjekta, int kvadratura,int vlasnik_id) {
        String query = "insert into kupljeni_stanovi (kupljen_stan_id, naziv_objekta, kvadratura,vlasnik_id)" +
                "values (?, ?, ?,?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setInt(1, kupljenStanId);
            statement.setString(2, nazivObjekta);
            statement.setInt(3, kvadratura);
            statement.setInt(4, vlasnik_id);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void insertIntoKupljenaKarta(int kupljenaId, String destinacija, int vlasnikKarte, int brojKarte) {
        String query = "insert into kupljena_karta(kupljena_id, broj_karte, vlasnik_karte, destinacija)" +
                "values (?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setInt(1, kupljenaId);
            statement.setInt(2, brojKarte);
            statement.setInt(3, vlasnikKarte);
            statement.setString(4, destinacija);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<KupljenaKarta> selectAllFromKupljenaKarta(Integer id) {
        List<KupljenaKarta> kupljenaKartaList = new ArrayList<>();
        String query = "select * from kupljena_karta WHERE vlasnik_karte = ?";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int kupljenaId = resultSet.getInt("kupljena_id");
                String destinacija = resultSet.getString("destinacija");
                int vlasnik = resultSet.getInt("vlasnik_karte");
                int brojKarte = resultSet.getInt("broj_karte");
                KupljenaKarta kupljenaKarta = new KupljenaKarta(kupljenaId, destinacija, vlasnik, brojKarte);
                kupljenaKartaList.add(kupljenaKarta);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return kupljenaKartaList;
    }
    public static void updateKarte(int karteId, int newBrojKarata) {
        String query = "UPDATE prevoz SET broj_prevoza = ? WHERE prevoz_id = ?";

        try  {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setInt(1, newBrojKarata);
            statement.setInt(2, karteId);
            statement.executeUpdate();
            connection.commit();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private JDBCUtils() {

    }

}

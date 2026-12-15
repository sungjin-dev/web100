// package com.web;

// import java.sql.Connection;
// import java.sql.PreparedStatement;
// import java.sql.ResultSet;
// import java.sql.SQLException;
// import java.util.ArrayList;
// import java.util.List;

// public class DBbookManager implements Management<Book>{
    
//     @Override 
//     public void addItem(Book book) {
//         String sql = "INSERT INTO book(title, author, publisher, price, description, date, saved_fileName) VALUES (?, ?)";

//         try (Connection conn = DBconnector.getConnection();
//                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

//             pstmt.setString(1, book.getTitle());
//             pstmt.setString(2, book.getAuthor());
//             pstmt.setString(3, book.getPublisher());
//             pstmt.setInt(4, book.getPrice());
//             pstmt.setString(5, book.getDescription());
//             pstmt.setString(6, book.getDate());
//             pstmt.setString(7, book.getSaved_fileName());

//             int rows = pstmt.executeUpdate();
//             System.out.println("저장된 행 수 : " + rows);

//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }
//     @Override 
//     public void updateItem(Book book) {

//         String sql = new StringBuilder()   
//             .append("UPDATE book SET ")
//             .append("title=?, ")
//             .append("author=? ")
//             .append("publisher=? ")
//             .append("price=? ")
//             .append("description=? ")
//             .append("date=? ")
//             .append("saved_fileName=? ")
//             .append("WHERE id=?")  
//             .toString();    
//         try (Connection conn = DBconnector.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(sql);) {

//             pstmt.setInt(1, book.getId());
//             pstmt.setString(2, book.getTitle());
//             pstmt.setString(3, book.getAuthor());
//             pstmt.setString(4, book.getPublisher());
//             pstmt.setInt(5, book.getPrice());
//             pstmt.setString(6, book.getDescription());
//             pstmt.setString(7, book.getDate());
//             pstmt.setString(8, book.getSaved_fileName());
//             pstmt.setString(8, book.getOrigin_fileName());
            
//             int rows = pstmt.executeUpdate();
//             System.out.println(rows == 0 ? "해당 ID의 도서가 없습니다." : "수정된 행 수 : " + rows);
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }
//     @Override 
//     public void deleteItem(int id) {

//         String sql = "DELETE FROM book WHERE id=?";

//         try (Connection conn = DBconnector.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(sql);) {
        
//             pstmt.setInt(1, id);
        
//             int rows = pstmt.executeUpdate();
//             System.out.println(rows == 0 ? "해당 ID의 도서가 없습니다." : "삭제된 행 수 : " + rows);
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }  
//     @Override
//     public List<Book> findAll() {
//         List<Book> list = new ArrayList<>();
//         String sql = "SELECT id, title, author, publisher, price, description, date, saved_fileName FROM book";

//         try (Connection conn = DBconnector.getConnection();
//             PreparedStatement pstmt = conn.prepareStatement(sql);
//             ResultSet rs = pstmt.executeQuery();) {
                
//             while (rs.next()) {
//                 list.add(new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getString("publisher"), rs.getInt("price"),  rs.getString("description"), rs.getString("date"), rs.getString("saved_fileName"), rs.getString("origin_fileName")));
//             } catch (SQLException e) {
//                 e.printStackTrace();
//             }
//             return list;
//         }  
//     } 
//     @Override
//         public Book findById(int id) {

//             String sql = "SELECT id, title, author FROM book WHERE id = ?";
//             try (Connection conn = DBconnector.getConnection();
//                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                     
//                 pstmt.setInt(1, id);

//                 try (ResultSet rs = pstmt.executeQuery()) {
//                     if (rs.next()) {
//                         return new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getString("publisher"), rs.getInt("price"),  rs.getString("description"), rs.getString("date"), rs.getString("saved_fileName"), rs.getString("origin_fileName"));
//                     }
//                 }
//             } catch (SQLException e) {
//                 e.printStackTrace();
//             }
//             return null;   
//         }
// }    





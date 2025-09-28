package effective.mobile.bank.repositories;


import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import effective.mobile.bank.entitiy.User;


import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String username);
    @Query(value = "select id from users where username= :username",nativeQuery = true)
    Long findUserByUsername(@Param("username") String username);
    @Query(value = "select name from users where id=:id",nativeQuery = true)
    String findUserNameById(@Param("id") Long id);


}

package api.test;

import api.endpoints.UserEndPoint;
import api.payload.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTests {

    Faker faker;
    User userpayload;

    @BeforeClass
            public void setupData()

    {

        faker=new Faker();
        userpayload=new User();

        userpayload.setId(faker.idNumber().hashCode());
        userpayload.setEmail(faker.internet().safeEmailAddress());
        userpayload.setFirstName(faker.name().firstName());
        userpayload.setPassword(faker.internet().password(5,10));
        userpayload.setLastName(faker.name().lastName());
        userpayload.setUsername(faker.name().username());
        userpayload.setPhone(faker.phoneNumber().cellPhone());
           }
            @Test(priority=1)
           public void testPostUser()
            {

                Response response=UserEndPoint.createUser(userpayload);
                response.then().log().all();
                Assert.assertEquals(response.getStatusCode(),200);

            }
            @Test(priority=2)
            public void testGetUserByName()
            {

                Response response=UserEndPoint.resdUser(this.userpayload.getUsername());
                response.then().log().all();
                Assert.assertEquals(response.getStatusCode(),200);
            }
    @Test(priority=3)
    public void testupdateUserByName()
    {
        userpayload.setEmail(faker.internet().safeEmailAddress());
        userpayload.setFirstName(faker.name().firstName());
        userpayload.setLastName(faker.name().lastName());
        Response response=UserEndPoint.updateUser(this.userpayload.getUsername(),userpayload);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);
    }



    @Test(priority=4)
    public void testdeleteUserByName()
    {

        Response response=UserEndPoint.deleteUser(this.userpayload.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);


    }

}

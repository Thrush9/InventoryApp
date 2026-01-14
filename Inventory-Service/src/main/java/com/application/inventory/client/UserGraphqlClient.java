package com.application.inventory.client;

import com.application.inventory.model.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.stereotype.Component;

@Component
public class UserGraphqlClient {

    @Autowired
    private HttpGraphQlClient httpGraphQlClient;

    public UserResponse fetchUsers() {
        String graphqlQuery = """
                query Users {
                    users {
                        message
                        userList {
                            id
                            name
                            email
                            active
                        }
                    }
                }
                """;
        return httpGraphQlClient.document(graphqlQuery)
                .retrieve("users")
                .toEntity(UserResponse.class).block();
    }

    public UserResponse fetchUserById(Integer id) {
        String graphqlQuery = String.format("""
                query User {
                     user(id: %d) {
                         message
                         user {
                             id
                             name
                             email
                             active
                         }
                     }
                 }
                """, id);
        return httpGraphQlClient.document(graphqlQuery)
                .retrieve("user")
                .toEntity(UserResponse.class).block();
    }
}
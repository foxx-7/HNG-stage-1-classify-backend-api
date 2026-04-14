built with springboot , api recieves incoming request at endpoint: /api/classify/ and takes name parameter as request parameter which cannot contain numeric characters. 
this name parameter is used to retrieve user data from https://api.genderize.io/ . the collected data is then processed to return user data calling out name, sample size, probability and confidence grading. 

                STACK COMPONENTS
framework: springboot(version 4.0.5),
jdk: java 17,
build:  maven,
packaging os:  ,
packaging: docker,
deployment: 


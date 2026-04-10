$(function (){
   $('.send-message').on('click', function (){
       $('/test1' , {}, function (response){
           alert(response)
       })
   });

});
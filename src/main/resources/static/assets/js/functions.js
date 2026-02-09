'use strict';

/**
 * Send (Ajax Request)
 *
 * @param  object $sender
 * @return void
 */
function send($sender) {
  $('#form-error').addClass('d-none');

  var button = $sender.find('[type="submit"]');
  var action = $sender.attr('action');
  var requestType = $sender.attr('method');
  var input = $sender.serializeArray();
  var formInput = input;
  var ajaxJson = {}, fileInput;

  // Required data to make the successful form request:
  ajaxJson.url = action;
  ajaxJson.method = requestType;
  ajaxJson.data = formInput;

  // Manage the successful (form submission) response:
  ajaxJson.success = function (r) {
    var response = $.parseJSON(r);

    // Handle the form responses:
    if (response.status == 'move') {
      window.location = response.message;
    } else if (response.status == 'false') {
      $('#form-error').html(response.message);
      $('#form-error').removeClass('d-none');
    }
  };

  // Send an ajax request to the given URL in the
  // action attribute (with your own input fields):
  $.ajax(ajaxJson).done(function () {
    // Change the submit button state to normal:
    button.removeAttr('disabled');
  });
}
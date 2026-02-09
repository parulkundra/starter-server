'use strict';

$(function () {
  $('#ajax-form, .ajax-form').on('submit', function (e) {
    var $form = $(this);

    // Prevent the default behaviour of the form to
    // avoid refreshing or moving:
    e.preventDefault();

    // Change the state and text of the form submit button:
    $(this).find('[type="submit"]').attr('disabled', 'true');

    // Check if the Google reCaptcha plugin and site key is added:
    if (typeof grecaptcha !== 'undefined' && grsitekey != '') {
      grecaptcha.ready(function () {
        // Send the ajax request to Google's server and assign
        // the token to the requester form:
        grecaptcha.execute(grsitekey, { action: 'submit' }).then(function (token) {
          $('#gr-action').val('submit');
          $('#gr-token').val(token);

          // If the Google's server is returned a token,
          // send an ajax request to sender file:
          if ($('#gr-token').val() != '') send($form);
        });
      });
    } else {
      // Send form request if the Google reCaptcha plugin
      // or the related site key is missing:
      send($(this));
    }
  });
});
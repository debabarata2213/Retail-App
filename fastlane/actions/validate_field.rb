module Fastlane
  module Actions
    class ValidateFieldAction < Action
      def self.run(params)
        field_name = params[:field_name]
        field_value = params[:field_value]
        allowed_values = params[:allowed_values]

        # Ensure allowed_values is an array
        unless allowed_values.is_a?(Array)
          UI.user_error!("allowed_values must be an array")
        end

        # Validate the field_value
        unless allowed_values.include?(field_value)
          UI.user_error!("Invalid #{field_name}: #{field_value}. Must be one of #{allowed_values.join(', ')}")
        end

        UI.message("#{field_name.capitalize} is valid: #{field_value}")
      end

      def self.description
        "Validates if a given field's value is within the allowed values"
      end

      def self.available_options
        [
          FastlaneCore::ConfigItem.new(key: :field_name,
                                       description: "The name of the field being validated",
                                       optional: false,
                                       type: String),
          FastlaneCore::ConfigItem.new(key: :field_value,
                                       description: "The value of the field to validate",
                                       optional: false,
                                       type: String),
          FastlaneCore::ConfigItem.new(key: :allowed_values,
                                       description: "The array of allowed values for validation",
                                       optional: false,
                                       type: Array)
        ]
      end

      def self.is_supported?(platform)
        true
      end
    end
  end
end
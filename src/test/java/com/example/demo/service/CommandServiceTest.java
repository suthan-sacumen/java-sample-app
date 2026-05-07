package com.example.demo.service;

import com.example.demo.domain.Command;
import com.example.demo.domain.CommandResult;
import com.example.demo.repository.CommandRepository;
import com.example.demo.validator.CommandValidator;
import com.example.demo.exception.InvalidCommandException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
@DisplayName("CommandService unit tests")
class CommandServiceTest {

    @Mock
    private CommandRepository commandRepository;

    @Mock
    private CommandValidator commandValidator;

    @InjectMocks
    private CommandService commandService;

    @Nested
    @DisplayName("execute()")
    class Execute {

        @Test
        @DisplayName("should execute command successfully when valid")
        void shouldExecuteCommandSuccessfullyWhenValid() {
            Command command = new Command("DEPLOY", "app1");
            CommandResult expectedResult = new CommandResult("SUCCESS");

            given(commandValidator.validate(command)).willReturn(true);
            given(commandRepository.save(command)).willReturn(expectedResult);

            CommandResult actualResult = commandService.execute(command);

            assertSame(expectedResult, actualResult);
            then(commandValidator).should().validate(command);
            then(commandRepository).should().save(command);
        }

        @Test
        @DisplayName("should throw InvalidCommandException when command is not valid")
        void shouldThrowExceptionWhenCommandIsInvalid() {
            Command command = new Command("INVALID", "");
            String errorMessage = "Command payload is missing";

            willThrow(new InvalidCommandException(errorMessage))
                    .given(commandValidator).validate(command);

            InvalidCommandException exception = assertThrows(
                    InvalidCommandException.class,
                    () -> commandService.execute(command)
            );

            assertSame(errorMessage, exception.getMessage());
            then(commandValidator).should().validate(command);
            then(commandRepository).shouldHaveNoInteractions();
        }

        @Test
        @DisplayName("should propagate repository exception when save fails")
        void shouldPropagateExceptionWhenRepositoryFails() {
            Command command = new Command("RESTART", "svc3");
            RuntimeException persistenceError = new RuntimeException("DB connection lost");

            given(commandValidator.validate(command)).willReturn(true);
            given(commandRepository.save(command)).willThrow(persistenceError);

            RuntimeException exception = assertThrows(
                    RuntimeException.class,
                    () -> commandService.execute(command)
            );

            assertSame(persistenceError, exception);
            then(commandValidator).should().validate(command);
            then(commandRepository).should().save(command);
        }
    }

    @Nested
    @DisplayName("getCommandHistory()")
    class GetCommandHistory {

        @Test
        @DisplayName("should delegate to repository and return results")
        void shouldDelegateToRepositoryAndReturnResults() {
            List<CommandResult> expectedHistory = List.of(
                    new CommandResult("COMPLETED"),
                    new CommandResult("FAILED")
            );
            given(commandRepository.findAll()).willReturn(expectedHistory);

            List<CommandResult> actualHistory = commandService.getCommandHistory();

            assertSame(expectedHistory, actualHistory);
            then(commandRepository).should().findAll();
        }
    }
}